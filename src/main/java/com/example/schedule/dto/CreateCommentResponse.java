package com.example.schedule.dto;

import java.time.LocalDateTime;

public class CreateCommentResponse {

    private final Long id;
    private final Long scheduleId;
    private final String content;
    private final String writerName;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public CreateCommentResponse(Long id, Long scheduleId, String content, String writerName,
                                 LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.scheduleId = scheduleId;
        this.content = content;
        this.writerName = writerName;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

}

