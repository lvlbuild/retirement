package common.config;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.example.common.Constants;
import com.example.common.config.JwtInterceptor;
import com.example.common.enums.ResultCodeEnum;
import com.example.common.enums.RoleEnum;
import com.example.entity.Account;
import com.example.exception.CustomException;
import com.example.service.AdminService;
import com.example.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class JwtInterceptorTest {

    private JwtInterceptor jwtInterceptor;

    private HttpServletRequest request;
    private HttpServletResponse response;

    private AdminService adminService;
    private UserService userService;

    @BeforeEach
    void setUp() {
        adminService = mock(AdminService.class);
        userService = mock(UserService.class);

        jwtInterceptor = new JwtInterceptor();
        jwtInterceptor.adminService = adminService;
        jwtInterceptor.userService = userService;

        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);
    }

    @Test
    void testMissingTokenThrowsException() {
        when(request.getHeader(Constants.TOKEN)).thenReturn(null);
        when(request.getParameter(Constants.TOKEN)).thenReturn(null);

        assertThrows(CustomException.class, () -> jwtInterceptor.preHandle(request, response, null));
    }

    @Test
    void testInvalidTokenFormatThrowsException() {
        when(request.getHeader(Constants.TOKEN)).thenReturn("invalid-token");

        assertThrows(CustomException.class, () -> jwtInterceptor.preHandle(request, response, null));
    }

    @Test
    void testValidAdminToken() {
        Account adminAccount = new Account();
        adminAccount.setId(1);
        adminAccount.setPassword("admin123");
        adminAccount.setRole(RoleEnum.ADMIN.name());

        String token = JWT.create()
                .withAudience("1-" + RoleEnum.ADMIN.name())
                .sign(Algorithm.HMAC256(adminAccount.getPassword()));

        when(request.getHeader(Constants.TOKEN)).thenReturn(token);
        when(adminService.selectById(1)).thenReturn(adminAccount);

        boolean result = jwtInterceptor.preHandle(request, response, null);
        assertTrue(result);
    }

    @Test
    void testUserNotFoundThrowsException() {
        String token = JWT.create()
                .withAudience("999-USER")
                .sign(Algorithm.HMAC256("password"));

        when(request.getHeader(Constants.TOKEN)).thenReturn(token);
        when(userService.selectById(999)).thenReturn(null);

        assertThrows(CustomException.class, () -> jwtInterceptor.preHandle(request, response, null));
    }

    @Test
    void testInvalidTokenSignatureThrowsException() {
        Account userAccount = new Account();
        userAccount.setId(1);
        userAccount.setPassword("user123");
        userAccount.setRole(RoleEnum.USER.name());

        String wrongPasswordToken = JWT.create()
                .withAudience("1-" + RoleEnum.USER.name())
                .sign(Algorithm.HMAC256("wrongpassword")); // 错误签名

        when(request.getHeader(Constants.TOKEN)).thenReturn(wrongPasswordToken);
        when(userService.selectById(1)).thenReturn(userAccount);

        assertThrows(CustomException.class, () -> jwtInterceptor.preHandle(request, response, null));
    }
}

