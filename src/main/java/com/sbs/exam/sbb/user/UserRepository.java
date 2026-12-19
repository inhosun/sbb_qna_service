package com.sbs.exam.sbb.user;

import com.sbs.exam.sbb.RepositoryUtil;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface UserRepository extends JpaRepository<SiteUser, Long> , RepositoryUtil {
    boolean existsByUsername(String username);
    Optional<SiteUser> findByUsername(String username);

    @Transactional
    @Modifying //생략가능
    @Query(value = "ALTER TABLE SITE_USER AUTO_INCREMENT = 1", nativeQuery = true)
    void truncate();

}
