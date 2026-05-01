package com.example.announcementbff.dto.response;

import lombok.Data;

@Data
public class CommentResponse {
    private Long id;
    private Long userId;
    private String text;
}
