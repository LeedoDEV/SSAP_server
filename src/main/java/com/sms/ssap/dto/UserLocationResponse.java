package com.sms.ssap.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserLocationResponse {
    private String userName;
    private Double latitude;
    private Double longitude;
    private String address;
}