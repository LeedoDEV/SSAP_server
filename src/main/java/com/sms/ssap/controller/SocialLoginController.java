package com.sms.ssap.controller;

import com.sms.ssap.dto.SignupResponse;
import com.sms.ssap.dto.SocialLoginRequest;
import com.sms.ssap.dto.SocialUserInfo;
import com.sms.ssap.service.SocialLoginService;
import com.sms.ssap.service.SiteuserService;
import com.sms.ssap.table.Siteuser;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class SocialLoginController {

    private final SocialLoginService socialLoginService;
    private final SiteuserService siteuserService;

    @PostMapping("/social-login")
    public SignupResponse socialLogin(@RequestBody SocialLoginRequest req) {

        SocialUserInfo info = socialLoginService.getUserInfo(req.getProvider(), req.getAccessToken());
        Siteuser user = siteuserService.findOrCreate(info);

        return new SignupResponse(true, "SOCIAL_LOGIN", user.getId());
    }
}
