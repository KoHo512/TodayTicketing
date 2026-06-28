package com.koho.todayticketing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication
public class TodayTicketingApplication {

    public static void main(String[] args) {
        SpringApplication.run(TodayTicketingApplication.class, args);
    }

}
