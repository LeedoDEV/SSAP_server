package com.sms.ssap.table;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer role_Id;

    @Column
    private String role_Name; // "방장", "회원" 등

    private Integer power;

    @ManyToOne
    @JoinColumn(name = "group_id") // DB 컬럼명 명시
    private Team group; // 팀 정보

    // ★ [추가됨] ERD에는 있는데 코드에 빠져있던 부분!
    // 이 역할이 '누구'의 것인지 알아야 합니다.
    @ManyToOne
    @JoinColumn(name = "user_id") // DB 컬럼명 명시
    private Siteuser user;
}