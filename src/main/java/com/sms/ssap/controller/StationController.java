package com.sms.ssap.controller;

import com.sms.ssap.dto.StationResponse;
import com.sms.ssap.repository.StationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/station")
@CrossOrigin(origins = "*")
public class StationController {

    private final StationRepository stationRepository;

    @GetMapping("/list")
    public List<StationResponse> getAllStations() {
        return stationRepository.findAll().stream()
                .map(station -> new StationResponse(
                        station.getName(),
                        station.getLatitude(),
                        station.getLongitude(),
                        station.getWeighting()
                ))
                .toList();
    }
}