package com.sms.ssap.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data // ★ Getter/Setter, toString 등을 자동 생성해줍니다.
@NoArgsConstructor
@AllArgsConstructor
public class TeamRequest {
    // 롬복을 쓸 때는 필드를 private으로 감추는 것이 정석입니다.
    private Long userId;
    private String name;
    private String role;
    private String intro;
    private String inviteLink;
}