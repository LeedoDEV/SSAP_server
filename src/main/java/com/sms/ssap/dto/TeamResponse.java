package com.sms.ssap.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TeamResponse {
    private Long id;
    private String name;
    private String role;
    private String intro;
    private String inviteLink;
    private SiteuserResponse owner;
}
