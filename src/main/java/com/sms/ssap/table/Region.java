package com.sms.ssap.table;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
@Table(name = "region")
public class Region {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private Siteuser user;

    private String regionName; // 별명

    private String address;    // ★ [추가] 실제 주소

    private Float latitude;
    private Float longitude;
    private Integer priority;
    private String placeType;
}