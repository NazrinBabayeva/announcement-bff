package com.example.announcementbff.service.impl;

import com.example.announcementbff.dto.request.AnnouncementCreateRequest;
import com.example.announcementbff.dto.request.AnnouncementUpdateRequest;
import com.example.announcementbff.dto.response.AnnouncementResponse;
import com.example.announcementbff.dto.response.CommentResponse;
import com.example.announcementbff.service.AnnouncementBffService;
import com.example.announcementbff.service.client.AnnouncementClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnnouncementBffServiceImpl implements AnnouncementBffService {

    private final AnnouncementClient client;

    public AnnouncementResponse create(Long userId, AnnouncementCreateRequest request) {
        return client.create(userId, request);
    }

    public AnnouncementResponse update(Long userId, Long id, AnnouncementUpdateRequest request) {
        return client.update(userId, id, request);
    }

    public void deactivate(Long userId, Long id) {
        client.deactivate(userId, id);
    }

    public AnnouncementResponse getById(Long id) {
        return client.getById(id);
    }

    public List<AnnouncementResponse> getAll() {
        return client.getAll();
    }

    public void addComment(Long userId, Long announcementId, String text) {
        client.addComment(userId, announcementId, text);
    }

    public void deleteComment(Long userId, Long id) {
        client.deleteComment(userId, id);
    }

    public List<CommentResponse> getComments(Long announcementId) {
        return client.getComments(announcementId);
    }

    public void addToWishlist(Long userId, Long announcementId) {
        client.addToWishlist(userId, announcementId);
    }

    public void removeFromWishlist(Long userId, Long announcementId) {
        client.removeFromWishlist(userId, announcementId);
    }

    public List<Long> getWishlist(Long userId) {
        return client.getWishlist(userId);
    }
}