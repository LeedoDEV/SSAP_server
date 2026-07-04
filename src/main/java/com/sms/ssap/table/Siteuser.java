package com.sms.ssap.table;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Siteuser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 일반 회원가입 정보
    private String name;
    private String telecom;
    private String tel;
    private String email;

    @Column(unique = true)
    private String nickname;

    @Column(unique = true)
    private String userid;     // 소셜로그인-only 유저라면 null 일 수 있음

    private String password;   // 소셜로그인-only 유저라면 null 일 수 있음

    @Column(nullable = false)
    private boolean firstLogin = true;

    @Column(columnDefinition = "TEXT")
    private String profileImageBase64;

    // ⭐ 소셜 로그인용 필드
    @Column(unique = true)
    private String oauthId;   // 각 provider 의 고유 ID
    private String provider;  // "google", "kakao", "naver"

    // 주 교통수단
    private String transportation;

    private LocalDateTime regdt;
    private LocalDateTime edidt;

    @OneToMany(mappedBy = "owner")
    private List<Team> teams;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Region> regionList = new ArrayList<>();
}
