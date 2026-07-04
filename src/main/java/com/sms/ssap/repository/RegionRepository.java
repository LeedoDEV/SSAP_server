package com.sms.ssap.repository;

import com.sms.ssap.table.Region;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface RegionRepository extends JpaRepository<Region, Long> {
    List<Region> findByUserId(Long userId);

    // ★ [추가] 유저 ID와 장소 타입(HOME 등)으로 이미 저장된 데이터 찾기
    Optional<Region> findByUserIdAndPlaceType(Long userId, String placeType);
}