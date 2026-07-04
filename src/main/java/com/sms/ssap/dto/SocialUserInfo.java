package com.sms.ssap.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SocialUserInfo {
    private String oauthId;     // "kakao_123123"
    private String nickname;
    private String email;
    private String profileImage;
    private String provider;
}
