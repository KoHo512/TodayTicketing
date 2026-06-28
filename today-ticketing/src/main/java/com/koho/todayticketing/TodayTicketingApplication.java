package com.koho.todayticketing;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.koho.todayticketing.mapper")
public class TodayTicketingApplication {

    public static void main(String[] args) {
        SpringApplication.run(TodayTicketingApplication.class, args);
    }
}
