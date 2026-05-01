package com.example.announcementbff.dto.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class AnnouncementCreateRequest {

    private String title;

    private String description;

    private BigDecimal price;

    private Long productId;
}