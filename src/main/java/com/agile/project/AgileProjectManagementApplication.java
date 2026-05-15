package com.agile.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class AgileProjectManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(AgileProjectManagementApplication.class, args);
        System.out.println("\n" +
                "=======================================================\n" +
                "  🚀Agile Project Management API Started Successfully!\n" +
                "=======================================================\n" +
                "  📚 Swagger UI: http://localhost:9090/swagger-ui.html\n" +
                "  📡 API Docs: http://localhost:8080/api-docs\n" +
                "  🌐 Base URL: http://localhost:8080/api\n" +
                "=======================================================\n");
    }
}


