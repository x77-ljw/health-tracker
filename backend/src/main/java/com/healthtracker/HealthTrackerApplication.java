package com.healthtracker;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HealthTrackerApplication {

    public static void main(String[] args) {
        // 加载 .env 文件（从项目根目录或当前工作目录）
        try {
            Dotenv dotenv = Dotenv.configure()
                    .directory(".")
                    .ignoreIfMissing()
                    .load();
            
            // 将 .env 中的变量设置到系统环境变量中
            dotenv.entries().forEach(entry -> {
                System.setProperty(entry.getKey(), entry.getValue());
            });
        } catch (Exception e) {
            // 如果 .env 文件不存在或加载失败，尝试从系统环境变量读取
            System.out.println("警告: 无法加载 .env 文件，将使用系统环境变量");
        }
        
        SpringApplication.run(HealthTrackerApplication.class, args);
    }
}
