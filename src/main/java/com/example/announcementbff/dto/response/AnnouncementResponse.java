package com.example.announcementbff.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class AnnouncementResponse {

    private Long id;

    private String title;

    private String description;

    private BigDecimal price;

    private Long productId;

    private Long userId;

    private String status;

    private LocalDateTime createdAt;
}
