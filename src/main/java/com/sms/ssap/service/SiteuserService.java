package com.sms.ssap.service;

import com.sms.ssap.dto.SignupRequest;
import com.sms.ssap.dto.SignupResponse;
import com.sms.ssap.dto.SocialLoginRequest;
import com.sms.ssap.dto.SocialUserInfo;
import com.sms.ssap.repository.SiteuserRepository;
import com.sms.ssap.table.Siteuser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SiteuserService {

    private final SiteuserRepository userRepository;
    private final SocialLoginService socialLoginService;

    public boolean isUseridDuplicate(String userid) {
        return userRepository.existsByUserid(userid);
    }

    public boolean isTelDuplicate(String tel) {
        return userRepository.existsByTel(tel);
    }

    public boolean isEmailDuplicate(String email) {
        return userRepository.existsByEmail(email);
    }

    public boolean isNicknameDuplicate(String nickname) {
        return userRepository.existsByNickname(nickname);
    }

    public void signup(SignupRequest req) {
        Siteuser user = new Siteuser();

        user.setName(req.getName());
        user.setTelecom(req.getTelecom());
        user.setTel(req.getTel());
        user.setEmail(req.getEmail());
        user.setUserid(req.getUserid());
        user.setPassword(req.getPassword());
        user.setNickname(req.getNickname());
        user.setProfileImageBase64(req.getProfileImageBase64());
        user.setRegdt(LocalDateTime.now());
        user.setEdidt(LocalDateTime.now());

        userRepository.save(user);
    }

    public SignupResponse login(String userid, String password) {
        Siteuser user = userRepository.findByUseridAndPassword(userid, password);

        if (user == null) {
            return new SignupResponse(false, "아이디 또는 비밀번호가 올바르지 않습니다.", null);
        }

        boolean isFirst = user.isFirstLogin();
        if (isFirst) {
            user.setFirstLogin(false);
            userRepository.save(user);
            return new SignupResponse(true, "FIRST_LOGIN", user.getId());
        } else {
            return new SignupResponse(true, "NORMAL_LOGIN", user.getId());
        }
    }

    public Siteuser getByUserid(String userid) {
        return userRepository.findByUserid(userid);
    }

    /* ------------------ ⭐ 소셜 로그인 ------------------ */
    public Siteuser socialLogin(SocialLoginRequest req) {

        SocialUserInfo info = socialLoginService.getUserInfo(
                req.getProvider(), req.getAccessToken()
        );

        return userRepository.findByOauthIdAndProvider(info.getOauthId(), req.getProvider())
                .orElseGet(() -> {
                    // 신규 유저 생성
                    Siteuser user = new Siteuser();
                    user.setOauthId(info.getOauthId());
                    user.setProvider(req.getProvider());
                    user.setName(info.getNickname());
                    user.setEmail(info.getEmail());
                    user.setProfileImageBase64(null);  // 필요하면 picture를 Base64로 변환해서 넣어도 됨
                    user.setFirstLogin(true);
                    user.setRegdt(LocalDateTime.now());
                    user.setEdidt(LocalDateTime.now());
                    return userRepository.save(user);
                });
    }

    public Siteuser findOrCreate(SocialUserInfo info) {

        // provider + oauthId 기준으로 조회
        Optional<Siteuser> existing = userRepository.findByOauthIdAndProvider(
                info.getOauthId(), info.getProvider()
        );

        if (existing.isPresent()) {
            return existing.get();
        }

        // 신규 등록
        Siteuser user = new Siteuser();
        user.setOauthId(info.getOauthId());
        user.setProvider(info.getProvider());
        user.setName(info.getNickname());
        user.setEmail(info.getEmail());
        user.setProfileImageBase64(info.getProfileImage());
        user.setFirstLogin(true);

        return userRepository.save(user);
    }

    public boolean checkPassword(String email, String password) {
        Siteuser user = userRepository.findByEmailAndPassword(email, password);
        return user != null;
    }

    public boolean updatePassword(String email, String newPassword) {
        Siteuser user = userRepository.findByEmail(email);
        if (user != null) {
            user.setPassword(newPassword);
            userRepository.save(user);
            return true;
        }
        return false;
    }


    public boolean deleteUser(String email) {
        Siteuser user = userRepository.findByEmail(email);

        if (user != null) {
            userRepository.delete(user);
            return true;
        }
        return false;
    }

}
