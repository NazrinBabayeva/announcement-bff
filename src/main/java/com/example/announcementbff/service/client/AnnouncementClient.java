package com.example.announcementbff.service.client;

import com.example.announcementbff.dto.request.*;
import com.example.announcementbff.dto.response.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "announcement-ms", url = "http://localhost:8082")
public interface AnnouncementClient {

    @PostMapping("/v1/announcements")
    AnnouncementResponse create(
            @RequestHeader("X-User-Id") Long userId,
            @RequestBody AnnouncementCreateRequest request
    );

    @PutMapping("/v1/announcements/{id}")
    AnnouncementResponse update(
            @RequestHeader("X-User-Id") Long userId,
            @PathVariable Long id,
            @RequestBody AnnouncementUpdateRequest request
    );

    @PatchMapping("/v1/announcements/{id}/deactivate")
    void deactivate(
            @RequestHeader("X-User-Id") Long userId,
            @PathVariable Long id
    );

    @GetMapping("/v1/announcements/{id}")
    AnnouncementResponse getById(@PathVariable Long id);

    @GetMapping("/v1/announcements")
    List<AnnouncementResponse> getAll();

    @PostMapping("/v1/announcements/comments")
    void addComment(
            @RequestHeader("X-User-Id") Long userId,
            @RequestParam Long announcementId,
            @RequestBody String text
    );

    @DeleteMapping("/v1/announcements/comments/{id}")
    void deleteComment(
            @RequestHeader("X-User-Id") Long userId,
            @PathVariable Long id
    );

    @GetMapping("/v1/announcements/{announcementId}/comments")
    List<CommentResponse> getComments(@PathVariable Long announcementId);

    @PostMapping("/v1/announcements/wishlist")
    void addToWishlist(
            @RequestHeader("X-User-Id") Long userId,
            @RequestParam Long announcementId
    );

    @DeleteMapping("/v1/announcements/wishlist/{announcementId}")
    void removeFromWishlist(
            @RequestHeader("X-User-Id") Long userId,
            @PathVariable Long announcementId
    );

    @GetMapping("/v1/announcements/wishlist")
    List<Long> getWishlist(
            @RequestHeader("X-User-Id") Long userId
    );
}
