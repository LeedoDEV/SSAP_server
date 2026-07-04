package com.sms.ssap.dto;

import lombok.Data;

@Data
public class SocialLoginRequest {
    private String provider;
    private String accessToken;

    public SocialLoginRequest(String provider, String accessToken) {
        this.provider = provider;
        this.accessToken = accessToken;
    }
}
