package com.sms.ssap.service;

import com.sms.ssap.dto.DefaultResponse;
import com.sms.ssap.dto.VoteRequest;
import com.sms.ssap.repository.VoteRecordRepository;
import com.sms.ssap.table.VoteRecord;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class VoteService {

    private final VoteRecordRepository voteRecordRepository;

    @Transactional
    public DefaultResponse submitVote(VoteRequest req) {
        // 1. 해당 날짜에 대한 기존 투표 내역 삭제
        voteRecordRepository.deleteByUserIdAndVoteDate(req.getUserId(), req.getVoteDate());

        // 2. 새로운 선택 내역 저장
        for (String station : req.getSelectedList()) {
            VoteRecord record = new VoteRecord();
            record.setUserId(req.getUserId());
            record.setVoteDate(req.getVoteDate()); // 날짜 저장
            record.setStationName(station);

            voteRecordRepository.save(record);
        }

        return new DefaultResponse("success", "투표가 반영되었습니다.");
    }
}