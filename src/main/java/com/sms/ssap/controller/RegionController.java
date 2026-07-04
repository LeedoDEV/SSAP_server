package com.sms.ssap.controller;

import com.sms.ssap.dto.RegionRequest;
import com.sms.ssap.dto.RegionResponse;
import com.sms.ssap.dto.UserLocationResponse;
import com.sms.ssap.service.RegionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/region")
@CrossOrigin(origins = "*")
public class RegionController {

    private final RegionService regionService;

    @PostMapping("/add")
    public RegionResponse addRegion(@RequestBody RegionRequest req) {
        // 서비스에 요청 객체(DTO)를 그대로 넘겨서 처리합니다.
        return regionService.saveRegion(req);
    }

    @GetMapping("/group-locations")
    public List<UserLocationResponse> getGroupUserLocations(@RequestParam Long teamId) {
        return regionService.getGroupUserLocations(teamId);
    }
}