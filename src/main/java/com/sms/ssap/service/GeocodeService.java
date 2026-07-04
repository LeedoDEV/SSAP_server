package com.sms.ssap.service;

import com.fasterxml.jackson.databind.JsonNode;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value; // ✅ 중요!
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;          // ✅ 중요!
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriUtils;

import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class GeocodeService {

    @Value("${kakao.api-key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public double[] getLatLng(String address) {

        String url = "https://dapi.kakao.com/v2/local/search/address.json?query="
                + UriUtils.encode(address, StandardCharsets.UTF_8);

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "KakaoAK " + apiKey);

        HttpEntity<?> entity = new HttpEntity<>(headers);

        ResponseEntity<JsonNode> response =
                restTemplate.exchange(url, HttpMethod.GET, entity, JsonNode.class);

        JsonNode docs = response.getBody().get("documents");
        if (docs == null || docs.isEmpty()) return new double[]{0, 0};

        double lat = docs.get(0).get("y").asDouble();
        double lng = docs.get(0).get("x").asDouble();

        return new double[]{lat, lng};
    }
}
