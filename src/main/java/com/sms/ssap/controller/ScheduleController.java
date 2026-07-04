package com.sms.ssap.controller;

import com.sms.ssap.dto.ScheduleRequest;
import com.sms.ssap.dto.ScheduleResponse;
import com.sms.ssap.service.ScheduleService;
import com.sms.ssap.table.Schedule;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/schedule")
@CrossOrigin(origins = "*")
public class ScheduleController {

    private final ScheduleService scheduleService;

    @GetMapping("/list")
    public List<Schedule> getSchedules(@RequestParam Long userId) {
        return scheduleService.getSchedules(userId);
    }

    @PostMapping("/add")
    public ScheduleResponse addSchedule(@RequestBody ScheduleRequest req) {
        scheduleService.saveOrUpdate(req);  // ★ 새 일정 (id == null)
        return ScheduleResponse.builder()
                .success(true)
                .message("Schedule saved successfully")
                .build();
    }

    @PutMapping("/update/{id}")
    public ScheduleResponse updateSchedule(
            @PathVariable Long id,
            @RequestBody ScheduleRequest req
    ) {
        req.setId(id);                     // ★ path의 id를 DTO에 주입
        scheduleService.saveOrUpdate(req); // ★ 기존 일정 수정
        return ScheduleResponse.builder()
                .success(true)
                .message("Schedule updated successfully")
                .build();
    }

    @DeleteMapping("/delete/{id}")
    public ScheduleResponse deleteSchedule(@PathVariable Long id) {
        scheduleService.deleteSchedule(id);
        return ScheduleResponse.builder()
                .success(true)
                .message("Schedule deleted successfully")
                .build();
    }
}
