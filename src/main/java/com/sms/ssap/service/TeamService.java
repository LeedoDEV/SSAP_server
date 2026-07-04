package com.sms.ssap.service;

import com.sms.ssap.repository.RoleRepository;
import com.sms.ssap.repository.SiteuserRepository;
import com.sms.ssap.repository.TeamRepository;
import com.sms.ssap.table.Role;
import com.sms.ssap.table.Siteuser;
import com.sms.ssap.table.Team;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamRepository teamRepository;
    private final SiteuserRepository siteuserRepository;
    private final RoleRepository roleRepository;

    public List<Team> getTeamsByUser(Long userId) {
        return roleRepository.findByUserId(userId).stream()
                .map(Role::getGroup) // [수정] getTeam() -> getGroup() (필드명이 group이라서)
                .toList();
    }

    @Transactional
    public Team createTeam(Long userId, String name, String roleName, String intro, String inviteLink) {
        Siteuser user = siteuserRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Team team = new Team();
        team.setName(name);
        team.setRole(roleName);
        team.setIntro(intro);
        team.setInviteLink(inviteLink);
        team.setOwner(user);

        Team savedTeam = teamRepository.save(team);

        Role newRole = new Role();
        newRole.setGroup(savedTeam); // [수정] setTeam -> setGroup
        newRole.setUser(user);
        newRole.setRole_Name("방장");
        newRole.setPower(1);

        roleRepository.save(newRole);

        return savedTeam;
    }

    @Transactional
    public Team joinGroup(Long userId, String inviteCode) {
        Siteuser user = siteuserRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Team team = teamRepository.findByInviteLink(inviteCode)
                .orElseThrow(() -> new RuntimeException("Invalid invite code"));

        // [수정] existsByUserAndTeam -> existsByUserAndGroup
        if (roleRepository.existsByUserAndGroup(user, team)) {
            throw new RuntimeException("Already joined this group");
        }

        Role newRole = new Role();
        newRole.setGroup(team); // [수정] setTeam -> setGroup
        newRole.setUser(user);
        newRole.setRole_Name("회원");
        newRole.setPower(0);

        roleRepository.save(newRole);

        return team;
    }

    @Transactional
    public Team updateTeam(Long teamId, Map<String, String> req) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found"));

        if (req.containsKey("name")) team.setName(req.get("name"));
        if (req.containsKey("intro")) team.setIntro(req.get("intro"));
        if (req.containsKey("inviteLink")) team.setInviteLink(req.get("inviteLink"));

        return teamRepository.save(team);
    }

    @Transactional
    public void deleteTeam(Long teamId) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found"));

        // [수정] deleteAllByTeam -> deleteAllByGroup
        roleRepository.deleteAllByGroup(team);

        teamRepository.delete(team);
    }
}