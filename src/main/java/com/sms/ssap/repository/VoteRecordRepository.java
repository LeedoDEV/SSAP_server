package com.sms.ssap.repository;

import com.sms.ssap.table.VoteRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

public interface VoteRecordRepository extends JpaRepository<VoteRecord, Long> {

    // [수정] 해당 날짜에 이 유저가 한 투표 내역 삭제
    @Transactional
    void deleteByUserIdAndVoteDate(Long userId, LocalDate voteDate);
}