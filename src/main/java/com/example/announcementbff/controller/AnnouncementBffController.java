package com.example.announcementbff.controller;

import com.example.announcementbff.dto.request.AnnouncementCreateRequest;
import com.example.announcementbff.dto.request.AnnouncementUpdateRequest;
import com.example.announcementbff.dto.response.AnnouncementResponse;
import com.example.announcementbff.dto.response.CommentResponse;
import com.example.announcementbff.service.AnnouncementBffService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bff/announcements")
@RequiredArgsConstructor
public class AnnouncementBffController {

    private final AnnouncementBffService service;

    private Long getUserId(HttpServletRequest request) {
        return (Long) request.getAttribute("userId");
    }

    @PostMapping
    public AnnouncementResponse create(HttpServletRequest request,
                                       @RequestBody AnnouncementCreateRequest dto) {
        return service.create(getUserId(request), dto);
    }

    @PutMapping("/{id}")
    public AnnouncementResponse update(HttpServletRequest request,
                                       @PathVariable Long id,
                                       @RequestBody AnnouncementUpdateRequest dto) {
        return service.update(getUserId(request), id, dto);
    }

    @PatchMapping("/{id}/deactivate")
    public void deactivate(HttpServletRequest request,
                           @PathVariable Long id) {
        service.deactivate(getUserId(request), id);
    }

    @GetMapping("/{id}")
    public AnnouncementResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<AnnouncementResponse> getAll() {
        return service.getAll();
    }

    @PostMapping("/comments")
    public void addComment(HttpServletRequest request,
                           @RequestParam Long announcementId,
                           @RequestBody String text) {
        service.addComment(getUserId(request), announcementId, text);
    }

    @DeleteMapping("/comments/{id}")
    public void deleteComment(HttpServletRequest request,
                              @PathVariable Long id) {
        service.deleteComment(getUserId(request), id);
    }

    @GetMapping("/{announcementId}/comments")
    public List<CommentResponse> getComments(@PathVariable Long announcementId) {
        return service.getComments(announcementId);
    }

    @PostMapping("/wishlist")
    public void addToWishlist(HttpServletRequest request,
                              @RequestParam Long announcementId) {
        service.addToWishlist(getUserId(request), announcementId);
    }

    @DeleteMapping("/wishlist/{announcementId}")
    public void removeFromWishlist(HttpServletRequest request,
                                   @PathVariable Long announcementId) {
        service.removeFromWishlist(getUserId(request), announcementId);
    }

    @GetMapping("/wishlist")
    public List<Long> getWishlist(HttpServletRequest request) {
        return service.getWishlist(getUserId(request));
    }
}