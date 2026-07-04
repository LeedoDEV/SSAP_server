package com.sms.ssap.controller;

import com.sms.ssap.dto.*;
import com.sms.ssap.repository.RoleRepository;
import com.sms.ssap.repository.TeamRepository;
import com.sms.ssap.service.TeamService;
import com.sms.ssap.table.Role;
import com.sms.ssap.table.Siteuser;
import com.sms.ssap.table.Team;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/team")
@CrossOrigin(origins = "*")
public class TeamController {

    private final TeamService teamService;
    private final TeamRepository teamRepository;
    private final RoleRepository roleRepository;

    @GetMapping("/list")
    public List<TeamResponse> getTeamList(@RequestParam Long userId) {
        return teamService.getTeamsByUser(userId).stream()
                .map(this::convertToResponse)
                .toList();
    }

    @GetMapping("/members")
    public List<MemberDetailResponse> getTeamMembers(@RequestParam Long teamId) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found"));

        // [수정] findByTeam -> findByGroup
        List<Role> roles = roleRepository.findByGroup(team);

        return roles.stream()
                .map(role -> {
                    Siteuser user = role.getUser();
                    String regionName = "미설정";
                    if (user.getRegionList() != null && !user.getRegionList().isEmpty()) {
                        regionName = user.getRegionList().get(0).getRegionName();
                    }
                    return new MemberDetailResponse(
                            user.getId(), user.getNickname(), role.getRole_Name(), regionName
                    );
                })
                .toList();
    }

    @PostMapping("/create")
    public TeamResponse createTeam(@RequestBody TeamRequest req) {
        Team team = teamService.createTeam(
                req.getUserId(), req.getName(), req.getRole(), req.getIntro(), req.getInviteLink()
        );
        return convertToResponse(team);
    }

    @PostMapping("/join")
    public TeamResponse joinGroup(@RequestBody JoinGroupRequest req) {
        Team team = teamService.joinGroup(req.getUserId(), req.getInviteCode());
        return convertToResponse(team);
    }

    @PutMapping("/update/{teamId}")
    public Team updateTeam(@PathVariable Long teamId, @RequestBody Map<String, String> req) {
        return teamService.updateTeam(teamId, req);
    }

    @DeleteMapping("/delete/{teamId}")
    public void deleteTeam(@PathVariable Long teamId) {
        teamService.deleteTeam(teamId);
    }

    private TeamResponse convertToResponse(Team team) {
        return new TeamResponse(
                team.getId(),
                team.getName(),
                team.getRole(),
                team.getIntro(),
                team.getInviteLink(),
                new SiteuserResponse(
                        team.getOwner().getId(),
                        team.getOwner().getUserid(),
                        team.getOwner().getNickname()
                )
        );
    }
}