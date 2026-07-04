package com.sms.ssap.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StationResponse {
    private String stationName;
    private Double latitude;
    private Double longitude;
    private Integer weighting; // lineInfo 대신 weighting으로 사용
}