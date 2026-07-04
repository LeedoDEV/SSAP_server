package com.sms.ssap.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MemberDetailResponse {
    private Long userId;       // 유저 ID
    private String nickname;   // 닉네임
    private String role;       // 역할 (방장/회원)
    private String mainRegion; // 주 활동 지역
}