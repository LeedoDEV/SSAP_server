package com.sms.ssap.repository;

import com.sms.ssap.table.Siteuser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SiteuserRepository extends JpaRepository<Siteuser, Long> {

    boolean existsByUserid(String userid);
    boolean existsByTel(String tel);
    boolean existsByEmail(String email);
    boolean existsByNickname(String nickname);

    Siteuser findByUserid(String userid);
    Siteuser findByUseridAndPassword(String userid, String password);

    Optional<Siteuser> findByOauthIdAndProvider(String oauthId, String provider);

    Siteuser findByEmailAndPassword(String email, String password);

    Siteuser findByEmail(String email);

}
