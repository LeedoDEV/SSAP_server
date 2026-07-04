package com.sms.ssap.repository;

import com.sms.ssap.table.Station;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StationRepository extends JpaRepository<Station, Long> {
    // findAll()은 기본 제공되므로 추가 메서드 불필요
}