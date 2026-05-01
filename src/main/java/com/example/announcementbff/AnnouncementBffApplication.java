package com.example.announcementbff;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class AnnouncementBffApplication {

    public static void main(String[] args) {
        SpringApplication.run(AnnouncementBffApplication.class, args);
    }

}
