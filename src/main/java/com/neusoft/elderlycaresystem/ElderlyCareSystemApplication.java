package com.neusoft.elderlycaresystem;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;

import java.awt.Desktop;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

@SpringBootApplication
@MapperScan("com.neusoft.elderlycaresystem.mapper")
public class ElderlyCareSystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(ElderlyCareSystemApplication.class, args);
    }

    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL));
        return interceptor;
    }

    @Bean
    public CommandLineRunner openBrowser() {
        return args -> {
            // Give the server enough time to fully start
            try {
                Thread.sleep(4000);
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
                return;
            }

            String url = "http://localhost:8080/login";
            System.out.println(">>> Auto-opening browser: " + url);

            // Try Desktop API first (macOS / Linux / some Windows)
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                try {
                    Desktop.getDesktop().browse(new URI(url));
                    System.out.println(">>> Browser opened via Desktop API");
                    return;
                } catch (IOException | URISyntaxException e) {
                    System.out.println(">>> Desktop API failed, trying fallback...");
                }
            }

            // Fallback: Windows cmd start
            try {
                Runtime.getRuntime().exec(new String[]{"cmd", "/c", "start", url});
                System.out.println(">>> Browser opened via cmd /c start");
            } catch (IOException e) {
                System.out.println(">>> Browser auto-open failed completely: " + e.getMessage());
            }
        };
    }
}
