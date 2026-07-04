package com.sms.ssap.table;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;           // 일정 등록한 유저 ID
    private String nickname;
    private String title;
    private String memo;

    private LocalDate date;
    private Integer color;

    private String startTime;
    private String endTime;

    private Boolean isVoting;

    @ElementCollection
    private List<String> groupIds;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    private List<VoteItem> voteItems;
}

