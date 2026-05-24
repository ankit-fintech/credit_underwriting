package com.ankitbharadwaj.creditunderwriting;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.ankitbharadwaj.creditunderwriting.repository")
@EntityScan(basePackages  = "com.ankitbharadwaj.creditunderwriting.entity")
public class CreditUnderwritingApplication {

    public static void main(String[] args) {
        SpringApplication.run(CreditUnderwritingApplication.class, args);
    }

}
