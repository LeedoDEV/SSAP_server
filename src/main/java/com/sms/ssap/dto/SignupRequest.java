package com.sms.ssap.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignupRequest {
    private String name;
    private String telecom;
    private String tel;
    private String email;
    private String userid;
    private String password;
    private String nickname;
    private String profileImageBase64; // Base64 인코딩된 문자열
}
