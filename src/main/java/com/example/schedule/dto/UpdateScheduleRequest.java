package com.example.schedule.dto;

import lombok.Getter;

@Getter
public class UpdateScheduleRequest {

    private String title;
    private String content;
    private String writerName;
    private String password;
}
