package com.example.announcementbff.dto.request;

import lombok.Data;

@Data
public class AnnouncementUpdateRequest {
    private String title;
    private String description;
    private Double price;
}
