package com.sms.ssap.table;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Getter @Setter
@Table(name = "vote_record")
public class VoteRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "vote_date")
    private LocalDate voteDate; // [수정] 일정 ID 대신 날짜 저장

    @Column(name = "station_name")
    private String stationName;
}