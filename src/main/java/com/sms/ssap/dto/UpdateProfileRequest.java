package com.sms.ssap.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateProfileRequest {
    private Long userId;
    private String nickname;
    private String transportation;
    private String mainLocation;

    private String homeName;
    private String homeAddr;

    private String companyName;
    private String companyAddr;

    private String otherName;
    private String otherAddr;

    private String profileImageBase64;
}