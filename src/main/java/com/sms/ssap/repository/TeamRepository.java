package com.sms.ssap.repository;

import com.sms.ssap.table.Team;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TeamRepository extends JpaRepository<Team, Long> {

    List<Team> findByOwnerId(Long userId);

    // ★ [추가] 초대 링크(코드)로 팀 찾기
    Optional<Team> findByInviteLink(String inviteLink);
}
