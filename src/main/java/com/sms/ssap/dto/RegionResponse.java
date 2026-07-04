package com.sms.ssap.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegionResponse {
    private Long regionId;
    private String regionName;
    private Double latitude;  // ★ 추가됨
    private Double longitude; // ★ 추가됨
    private Integer priority;
    private String placeType;
}