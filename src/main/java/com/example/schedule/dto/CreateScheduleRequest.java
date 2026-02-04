package com.example.schedule.dto;

import lombok.Getter;
import org.antlr.v4.runtime.misc.NotNull;

@Getter
public class CreateScheduleRequest {

    private String title;
    private String content;
    private String writerName;
    private String password;
}
