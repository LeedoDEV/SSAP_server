package com.sms.ssap.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserProfileResponse {
    private Long userId;
    private String nickname;
    private String transportation;
    private String mainLocation; // 주 활동 지역

    private String homeName;
    private String homeAddr;
    private Double homeLat; // ★ 추가됨: 집 위도
    private Double homeLng; // ★ 추가됨: 집 경도

    private String companyName;
    private String companyAddr;
    private Double companyLat; // ★ 추가됨
    private Double companyLng; // ★ 추가됨

    private String otherName;
    private String otherAddr;
    private Double otherLat; // ★ 추가됨
    private Double otherLng; // ★ 추가됨

    private String profileImageBase64;
}