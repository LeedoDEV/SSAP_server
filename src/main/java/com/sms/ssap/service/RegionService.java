package com.sms.ssap.service;

import com.sms.ssap.dto.RegionRequest;
import com.sms.ssap.dto.RegionResponse;
import com.sms.ssap.dto.UserLocationResponse; // ★ DTO 확인 필요
import com.sms.ssap.repository.RegionRepository;
import com.sms.ssap.repository.RoleRepository; // ★ Repository 확인 필요
import com.sms.ssap.repository.SiteuserRepository;
import com.sms.ssap.repository.TeamRepository; // ★ Repository 확인 필요
import com.sms.ssap.table.Region;
import com.sms.ssap.table.Role;
import com.sms.ssap.table.Siteuser;
import com.sms.ssap.table.Team;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RegionService {

    private final RegionRepository regionRepository;
    private final SiteuserRepository siteuserRepository;
    private final TeamRepository teamRepository;
    private final RoleRepository roleRepository;

    @Transactional
    public RegionResponse saveRegion(RegionRequest req) {
        Siteuser user = siteuserRepository.findById(req.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 기존 데이터 확인 (Upsert)
        Region region = regionRepository.findByUserIdAndPlaceType(req.getUserId(), req.getPlaceType())
                .orElse(new Region());

        region.setUser(user);
        region.setRegionName(req.getRegionName());
        region.setAddress(req.getAddress());
        region.setPriority(req.getPriority());
        region.setPlaceType(req.getPlaceType());

        if (req.getLatitude() != null) region.setLatitude(req.getLatitude().floatValue());
        if (req.getLongitude() != null) region.setLongitude(req.getLongitude().floatValue());

        Region saved = regionRepository.save(region);

        return new RegionResponse(
                saved.getId(),
                saved.getRegionName(),
                (double) saved.getLatitude(),
                (double) saved.getLongitude(),
                saved.getPriority(),
                saved.getPlaceType()
        );
    }

    // ★ [추가] 그룹 멤버들의 위치 정보를 조회하는 메서드
    @Transactional(readOnly = true) // ★ 조회 시 Lazy Loading 에러 방지
    public List<UserLocationResponse> getGroupUserLocations(Long teamId) {
        // 1. 팀 조회
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found"));

        // 2. 팀의 멤버(Role) 조회 (RoleRepository에 findByGroup이 있어야 함)
        List<Role> roles = roleRepository.findByGroup(team);

        List<UserLocationResponse> result = new ArrayList<>();

        // 3. 각 멤버의 주 위치(Priority = 0) 찾기
        for (Role role : roles) {
            Siteuser user = role.getUser();
            List<Region> regions = user.getRegionList();

            if (regions != null) {
                for (Region r : regions) {
                    // 우선순위가 0이고 좌표가 있는 지역만 추가
                    if (r.getPriority() == 0 && r.getLatitude() != null && r.getLongitude() != null) {
                        result.add(new UserLocationResponse(
                                user.getNickname(),
                                r.getLatitude().doubleValue(),
                                r.getLongitude().doubleValue(),
                                r.getAddress()
                        ));
                        break; // 한 유저당 하나만
                    }
                }
            }
        }
        return result;
    }
}