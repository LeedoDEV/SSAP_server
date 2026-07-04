package com.sms.ssap.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ScheduleResponse {
    private boolean success;
    private String message;
}
