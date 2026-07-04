package com.sms.ssap.service;

import com.sms.ssap.dto.SocialUserInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class SocialLoginService {

    private final RestTemplate restTemplate = new RestTemplate();

    public SocialUserInfo getUserInfo(String provider, String accessToken) {
        return switch (provider.toLowerCase()) {
            case "google" -> getGoogleUser(accessToken);
            case "kakao" -> getKakaoUser(accessToken);
            case "naver" -> getNaverUser(accessToken);
            default -> throw new IllegalArgumentException("지원하지 않는 provider: " + provider);
        };
    }

    /* ------------------ GOOGLE ------------------ */
    private SocialUserInfo getGoogleUser(String token) {

        String url = "https://www.googleapis.com/oauth2/v3/userinfo";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<Map> res =
                restTemplate.exchange(url, HttpMethod.GET, entity, Map.class);

        Map<String, Object> body = (Map<String, Object>) res.getBody();

        if (body == null) throw new RuntimeException("Google 응답이 비어있음");

        String sub = (String) body.get("sub");
        String name = (String) body.getOrDefault("name", "");
        String email = (String) body.getOrDefault("email", "");
        String picture = (String) body.getOrDefault("picture", "");
        String provider = (String) body.getOrDefault("provider", "");

        return new SocialUserInfo(sub, name, email, picture, provider);
    }

    /* ------------------ KAKAO ------------------ */
    private SocialUserInfo getKakaoUser(String token) {

        String url = "https://kapi.kakao.com/v2/user/me";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<Map> res =
                restTemplate.exchange(url, HttpMethod.GET, entity, Map.class);

        Map<String, Object> body = (Map<String, Object>) res.getBody();
        if (body == null) throw new RuntimeException("Kakao 응답이 비어있음");

        String id = String.valueOf(body.get("id"));

        Map<String, Object> kakaoAccount =
                (Map<String, Object>) body.getOrDefault("kakao_account", Map.of());

        Map<String, Object> properties =
                (Map<String, Object>) body.getOrDefault("properties", Map.of());

        String name = (String) properties.getOrDefault("nickname", "");
        String email = (String) kakaoAccount.getOrDefault("email", "");
        String picture = (String) properties.getOrDefault("profile_image", "");
        String provider = (String) properties.getOrDefault("provider", "");

        return new SocialUserInfo(id, name, email, picture, provider);
    }

    /* ------------------ NAVER ------------------ */
    private SocialUserInfo getNaverUser(String token) {

        String url = "https://openapi.naver.com/v1/nid/me";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<Map> res =
                restTemplate.exchange(url, HttpMethod.GET, entity, Map.class);

        Map<String, Object> body = (Map<String, Object>) res.getBody();
        if (body == null) throw new RuntimeException("Naver 응답이 비어있음");

        Map<String, Object> response =
                (Map<String, Object>) body.getOrDefault("response", Map.of());

        String id = (String) response.getOrDefault("id", "");
        String name = (String) response.getOrDefault("name", "");
        String email = (String) response.getOrDefault("email", "");
        String picture = (String) response.getOrDefault("profile_image", "");
        String provider = (String) response.getOrDefault("provider", "");

        return new SocialUserInfo(id, name, email, picture, provider);
    }
}
