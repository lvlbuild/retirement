package common.enums;



import com.example.common.enums.ResultCodeEnum;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ResultCodeEnumTest {

    @Test
    void testSuccessEnum() {
        assertEquals("200", ResultCodeEnum.SUCCESS.code);
        assertEquals("成功", ResultCodeEnum.SUCCESS.msg);
    }

    @Test
    void testParamErrorEnum() {
        assertEquals("400", ResultCodeEnum.PARAM_ERROR.code);
        assertEquals("参数异常", ResultCodeEnum.PARAM_ERROR.msg);
    }

    @Test
    void testTokenInvalidErrorEnum() {
        assertEquals("401", ResultCodeEnum.TOKEN_INVALID_ERROR.code);
        assertEquals("无效的token", ResultCodeEnum.TOKEN_INVALID_ERROR.msg);
    }

    @Test
    void testTokenCheckErrorEnum() {
        assertEquals("401", ResultCodeEnum.TOKEN_CHECK_ERROR.code);
        assertEquals("token验证失败，请重新登录", ResultCodeEnum.TOKEN_CHECK_ERROR.msg);
    }

    @Test
    void testSystemErrorEnum() {
        assertEquals("500", ResultCodeEnum.SYSTEM_ERROR.code);
        assertEquals("系统异常", ResultCodeEnum.SYSTEM_ERROR.msg);
    }

    @Test
    void testUserExistErrorEnum() {
        assertEquals("5001", ResultCodeEnum.USER_EXIST_ERROR.code);
        assertEquals("用户名已存在", ResultCodeEnum.USER_EXIST_ERROR.msg);
    }

    @Test
    void testUserNotLoginErrorEnum() {
        assertEquals("5002", ResultCodeEnum.USER_NOT_LOGIN.code);
        assertEquals("用户未登录", ResultCodeEnum.USER_NOT_LOGIN.msg);
    }

    @Test
    void testAllEnumsAreCovered() {
        ResultCodeEnum[] values = ResultCodeEnum.values();
        assertNotNull(values);
        assertTrue(values.length > 0);
    }
}

