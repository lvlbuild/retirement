package common.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class WebConfigTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testUnprotectedPaths() throws Exception {
        // 不需要 token 的路径应返回 401（因为没有实际 controller）
        mockMvc.perform(get("/login"))
                .andExpect(status().isUnauthorized());

        mockMvc.perform(get("/register"))
                .andExpect(status().isUnauthorized());

        mockMvc.perform(get("/files/test.txt"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void testProtectedPathsWithoutToken() throws Exception {
        // 需要 token 的路径，未携带 token 应返回 401
        mockMvc.perform(get("/api/secure-endpoint"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void testProtectedPathsWithValidToken() throws Exception {
        // 假设你有一个生成合法 token 的工具方法
        String validToken = generateValidToken();

        mockMvc.perform(get("/api/secure-endpoint")
                        .header("Authorization", validToken))
                .andExpect(status().isOk()); // 实际行为取决于是否有对应 controller
    }

    private String generateValidToken() {
        // 这里只是示例，真实 token 应根据你的 JwtInterceptor 构造
        return "valid-token-here";
    }
}

