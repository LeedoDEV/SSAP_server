package com.sms.ssap.controller;

import com.sms.ssap.dto.*;
import com.sms.ssap.repository.SiteuserRepository; // ★ 추가됨
import com.sms.ssap.service.SiteuserService;
import com.sms.ssap.table.Region; // ★ 추가됨
import com.sms.ssap.table.Siteuser;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List; // ★ 추가됨
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
@CrossOrigin(origins = "*")
public class SiteuserController {

    private final SiteuserService userService;
    private final SiteuserRepository siteuserRepository; // ★ 추가됨 (프로필 조회용)

    // -------------------------------------------------------------------------
    // [기존] 회원가입 / 로그인 / 중복확인 관련 API
    // -------------------------------------------------------------------------

    @GetMapping("/check-duplicate")
    public Map<String, Boolean> checkDuplicate(
            @RequestParam String tel,
            @RequestParam String email) {

        boolean telExists = userService.isTelDuplicate(tel);
        boolean emailExists = userService.isEmailDuplicate(email);

        Map<String, Boolean> result = new HashMap<>();
        result.put("tel", telExists);
        result.put("email", emailExists);

        return result;
    }

    @GetMapping("/check-id")
    public Map<String, Boolean> checkId(@RequestParam String userid) {
        Map<String, Boolean> result = new HashMap<>();
        result.put("userid", userService.isUseridDuplicate(userid));
        return result;
    }

    @GetMapping("/check-nickname")
    public Map<String, Boolean> checkNickname(@RequestParam String nickname) {
        Map<String, Boolean> result = new HashMap<>();
        result.put("nickname", userService.isNicknameDuplicate(nickname));
        return result;
    }

    @PostMapping("/signup")
    public SignupResponse signup(@RequestBody SignupRequest request) {

        if (userService.isUseridDuplicate(request.getUserid())) {
            return new SignupResponse(false, "이미 사용 중인 아이디입니다.", null);
        }

        if (userService.isNicknameDuplicate(request.getNickname())) {
            return new SignupResponse(false, "이미 사용 중인 닉네임입니다.", null);
        }

        if (userService.isTelDuplicate(request.getTel())) {
            return new SignupResponse(false, "이미 사용 중인 전화번호입니다.", null);
        }

        if (userService.isEmailDuplicate(request.getEmail())) {
            return new SignupResponse(false, "이미 사용 중인 이메일입니다.", null);
        }

        userService.signup(request);
        Siteuser savedUser = userService.getByUserid(request.getUserid());
        return new SignupResponse(true, "회원가입 완료!", savedUser.getId());
    }

    @PostMapping("/login")
    public SignupResponse login(@RequestBody Map<String, String> request) {
        String userid = request.get("userid");
        String password = request.get("password");
        return userService.login(userid, password);
    }

    @PostMapping("/check-password")
    public Map<String, Object> checkPassword(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String password = request.get("password");

        boolean isValid = userService.checkPassword(email, password);

        Map<String, Object> response = new HashMap<>();
        response.put("success", isValid);
        response.put("message", isValid ? "비밀번호 일치" : "이메일 또는 비밀번호 불일치");

        return response;
    }

    @PostMapping("/update-password")
    public Map<String, Object> updatePassword(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String newPassword = request.get("newPassword");

        boolean updated = userService.updatePassword(email, newPassword);

        Map<String, Object> response = new HashMap<>();
        response.put("success", updated);
        response.put("message", updated ? "비밀번호 변경 완료" : "해당 이메일의 계정이 없습니다.");

        return response;
    }

    @PostMapping("/delete")
    public Map<String, Object> deleteUser(@RequestBody Map<String, String> request) {
        String email = request.get("email");

        boolean deleted = userService.deleteUser(email);

        Map<String, Object> response = new HashMap<>();
        response.put("success", deleted);
        response.put("message", deleted ? "계정 삭제 완료" : "해당 이메일의 유저가 존재하지 않습니다.");

        return response;
    }

    // -------------------------------------------------------------------------
    // ★ [추가] 프로필 조회 (좌표 포함) & 교통수단 수정 API
    // -------------------------------------------------------------------------

    @GetMapping("/profile")
    public UserProfileResponse getUserProfile(@RequestParam Long userId) {
        Siteuser user = siteuserRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserProfileResponse response = new UserProfileResponse();
        response.setUserId(user.getId());
        response.setNickname(user.getNickname());
        response.setTransportation(user.getTransportation());
        response.setProfileImageBase64(user.getProfileImageBase64());

        // 지역 정보(Region) 매핑 (좌표 포함)
        List<Region> regions = user.getRegionList();
        if (regions != null) {
            for (Region r : regions) {
                // 주 활동 지역 (Priority가 0이면 주 위치로 간주)
                if (r.getPriority() == 0) {
                    response.setMainLocation(r.getPlaceType());
                }

                if ("HOME".equals(r.getPlaceType())) {
                    response.setHomeName(r.getRegionName()); // 별명
                    response.setHomeAddr(r.getAddress());    // ★ [수정] 실제 주소 반환 (기존: r.getRegionName())
                    response.setHomeLat(r.getLatitude() != null ? r.getLatitude().doubleValue() : null);
                    response.setHomeLng(r.getLongitude() != null ? r.getLongitude().doubleValue() : null);
                } else if ("WORK".equals(r.getPlaceType())) {
                    response.setCompanyName(r.getRegionName());
                    response.setCompanyAddr(r.getAddress()); // ★ [수정]
                    response.setCompanyLat(r.getLatitude() != null ? r.getLatitude().doubleValue() : null);
                    response.setCompanyLng(r.getLongitude() != null ? r.getLongitude().doubleValue() : null);
                } else if ("OTHER".equals(r.getPlaceType())) {
                    response.setOtherName(r.getRegionName());
                    response.setOtherAddr(r.getAddress());   // ★ [수정]
                    response.setOtherLat(r.getLatitude() != null ? r.getLatitude().doubleValue() : null);
                    response.setOtherLng(r.getLongitude() != null ? r.getLongitude().doubleValue() : null);
                }
            }
        }

        return response;
    }

}