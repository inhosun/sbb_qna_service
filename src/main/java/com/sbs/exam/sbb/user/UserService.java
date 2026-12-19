package com.sbs.exam.sbb.user;

import com.sbs.exam.sbb.question.DataNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public SiteUser create(String username, String password, String email) throws UserDuplicateException, EmailDuplicateException{
        SiteUser siteUser = new SiteUser();
        siteUser.setUsername(username);
        siteUser.setPassword(passwordEncoder.encode(password));
        siteUser.setEmail(email);
        try {
            siteUser = userRepository.save(siteUser);
        } catch (DataIntegrityViolationException e) {
            boolean existUser = userRepository.existsByUsername(username);
            if(existUser) {
                throw new UserDuplicateException("중복된 사용자 ID가 있습니다!");
            } else {
                throw new EmailDuplicateException("중복된 이메일이 존재합니다");
            }
        }
        return siteUser;
    }

    public SiteUser getUser(String name) {
        return  userRepository.findByUsername(name)
                .orElseThrow(() -> new DataNotFoundException("해당 사용자를 찾을 수 없습니다."));
    }
}
