package com.example.announcementbff.service;

import com.example.announcementbff.dto.request.AnnouncementCreateRequest;
import com.example.announcementbff.dto.request.AnnouncementUpdateRequest;
import com.example.announcementbff.dto.response.AnnouncementResponse;
import com.example.announcementbff.dto.response.CommentResponse;

import java.util.List;

public interface AnnouncementBffService {

    AnnouncementResponse create(Long userId, AnnouncementCreateRequest request);

    AnnouncementResponse update(Long userId, Long id, AnnouncementUpdateRequest request);

    void deactivate(Long userId, Long id);

    AnnouncementResponse getById(Long id);

    List<AnnouncementResponse> getAll();

    void addComment(Long userId, Long announcementId, String text);

    void deleteComment(Long userId, Long id);

    List<CommentResponse> getComments(Long announcementId);

    void addToWishlist(Long userId, Long announcementId);

    void removeFromWishlist(Long userId, Long announcementId);

    List<Long> getWishlist(Long userId);
}
