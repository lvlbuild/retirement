package com.example;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.mapper")
public class SpringbootApplication {

    public static void main(String[] args) {

        // 1️⃣ 打印 JVM 和操作系统信息，帮助排查环境差异
        System.out.println("========== ENV INFO ==========");
        System.out.println("Java version: " + System.getProperty("java.version"));
        System.out.println("Java vendor: " + System.getProperty("java.vendor"));
        System.out.println("Java home: " + System.getProperty("java.home"));
        System.out.println("OS: " + System.getProperty("os.name") + " " + System.getProperty("os.arch"));
        System.out.println("User dir: " + System.getProperty("user.dir"));
        System.out.println("==============================\n");

        // 2️⃣ 强制使用 Logback 日志系统
        System.setProperty("org.springframework.boot.logging.LoggingSystem",
                "org.springframework.boot.logging.logback.LogbackLoggingSystem");

        // 3️⃣ 创建 SpringApplication 实例
        SpringApplication app = new SpringApplication(SpringbootApplication.class);
        app.setLogStartupInfo(true);
        // 打印启动信息
        app.setAddCommandLineProperties(true);
        // 支持命令行参数覆盖
        System.setProperty("debug", "true");
        // 开启 Spring Boot debug 模式

        // 4️⃣ 捕获启动异常，防止直接退出
        try {
            app.run(args);
        } catch (Exception e) {
            System.err.println("!!! Spring Boot 启动失败 !!!");
            e.printStackTrace(); // 打印完整异常堆栈
        }
    }

}
