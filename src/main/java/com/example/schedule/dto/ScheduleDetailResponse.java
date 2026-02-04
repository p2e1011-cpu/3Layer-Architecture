package com.example.schedule.dto;

import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter

public class ScheduleDetailResponse {

    // 일정 정보
    private final Long id;
    private final String title;
    private final String content;
    private final String writerName;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    // 댓글 목록
    private final List<CommentResponse> comments;

    public ScheduleDetailResponse(
            Long id,
            String title,
            String content,
            String writerName,
            LocalDateTime createdAt,
            LocalDateTime updatedAt,
            List<CommentResponse> comments
    ) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.writerName = writerName;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.comments = comments;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getWriterName() { return writerName; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public List<CommentResponse> getComments() { return comments; }
}
