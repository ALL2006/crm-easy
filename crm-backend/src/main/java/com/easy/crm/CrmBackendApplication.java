package com.easy.crm;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.easy.crm.mapper")
public class CrmBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(CrmBackendApplication.class, args);
        System.out.println("\n" +
                "======================================\n" +
                "   Easy CRM Backend Started!\n" +
                "   API: http://localhost:8081\n" +
                "======================================\n");
    }
}
