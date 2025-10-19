package com.exercise.devops.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder(toBuilder = true)
public class MessageDto {
    private String message;
    private String to;
    private String from;
    private String timeToLifeSec;
}
