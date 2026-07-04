package com.sms.ssap.dto;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class ScheduleRequest {

    private Long id;
    private Long userId;            // ★ 안드로이드에서 userId 전달
    private String nickname;
    private String title;
    private String memo;

    private LocalDate date;
    private List<String> groupIds;
    private Integer color;

    private String startTime;
    private String endTime;

    private Boolean isVoting;

    private List<VoteItemRequest> voteItems;
}
