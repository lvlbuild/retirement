package common.config;

import org.apache.catalina.core.ApplicationContext;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.filter.CorsFilter;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class CorsConfigTest {


    @Autowired
    private CorsFilter corsFilter;

    @Test
    void corsFilterShouldNotBeNull() {
        // 验证 CorsFilter 是否被正确加载到 Spring 容器中
        assertThat(corsFilter).isNotNull();
    }
}

