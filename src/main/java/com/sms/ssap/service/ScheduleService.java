package com.sms.ssap.service;

import com.sms.ssap.dto.ScheduleRequest;
import com.sms.ssap.dto.VoteItemRequest;
import com.sms.ssap.repository.ScheduleRepository;
import com.sms.ssap.table.Schedule;
import com.sms.ssap.table.VoteItem;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final ScheduleRepository repository;

    public List<Schedule> getSchedules(Long userId) {
        return repository.findByUserId(userId);
    }

    // ★ 추가 & 수정 공통
    public Schedule saveOrUpdate(ScheduleRequest req) {

        Schedule schedule = Schedule.builder()
                .id(req.getId())                  // id == null 이면 insert, 아니면 update
                .userId(req.getUserId())
                .nickname(req.getNickname())
                .title(req.getTitle())
                .memo(req.getMemo())
                .date(req.getDate())
                .color(req.getColor())
                .startTime(req.getStartTime())
                .endTime(req.getEndTime())
                .isVoting(req.getIsVoting())
                .groupIds(req.getGroupIds())
                .voteItems(req.getVoteItems() != null ?
                        req.getVoteItems().stream()
                                .map(this::toVoteItem)
                                .collect(Collectors.toList())
                        : null)
                .build();

        return repository.save(schedule);
    }

    private VoteItem toVoteItem(VoteItemRequest v) {
        return VoteItem.builder()
                .content(v.getContent())
                .count(v.getCount())
                .build();
    }

    public void deleteSchedule(Long id) {
        repository.deleteById(id);
    }
}
