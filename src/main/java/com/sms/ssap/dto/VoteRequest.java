package com.sms.ssap.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VoteRequest {
    private Long userId;
    private LocalDate voteDate; // [수정] 날짜 기준
    private List<String> selectedList;
}