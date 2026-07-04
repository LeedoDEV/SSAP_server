package com.sms.ssap.table;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
@Table(name = "team")
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;     // 그룹명
    private String role;     // 방장/회원
    private String intro;    // ⬅ 추가!
    private String inviteLink; // ⬅ 추가!

    @ManyToOne
    @JoinColumn(name = "user_id")
    private Siteuser owner;
}

