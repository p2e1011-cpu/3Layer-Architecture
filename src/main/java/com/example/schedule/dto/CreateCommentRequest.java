package com.example.schedule.dto;

import lombok.Getter;

@Getter
public class CreateCommentRequest {

    private String content;
    private String writerName;
    private String password;
}
