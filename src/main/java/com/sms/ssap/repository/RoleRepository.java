package com.sms.ssap.repository;

import com.sms.ssap.table.Role;
import com.sms.ssap.table.Siteuser;
import com.sms.ssap.table.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Role의 PK는 Integer이므로 <Role, Integer>
public interface RoleRepository extends JpaRepository<Role, Integer> {

    // 특정 그룹에 속한 모든 역할(멤버) 찾기
    List<Role> findByGroup(Team group);

    // ★ [추가] 특정 유저(userId)가 가지고 있는 모든 역할(소속 정보) 조회
    // (JPA가 user 객체의 id 필드를 기준으로 검색합니다)
    List<Role> findByUserId(Long userId);

    // ★ 팀 삭제 시, 해당 팀의 역할 데이터 모두 삭제
    @Transactional
    void deleteAllByGroup(Team group);

    // ★ [추가] 이미 가입한 유저인지 확인 (중복 가입 방지)
    boolean existsByUserAndGroup(Siteuser user, Team group);
}