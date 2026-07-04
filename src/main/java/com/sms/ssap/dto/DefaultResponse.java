package com.sms.ssap.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DefaultResponse {
    private String status;  // 예: "success" 또는 "fail"
    private String message; // 예: "작업이 완료되었습니다."
}