package com.stray.service;

import com.stray.entity.User;
import com.stray.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {
    
    private final UserRepository userRepository;
    
    @PostConstruct
    @Transactional
    public void initDefaultUser() {
        Optional<User> existingUser = userRepository.findByUsername("admin");
        if (existingUser.isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("123456");
            userRepository.save(admin);
            log.info("默认管理员账户已创建: admin/123456");
        } else {
            log.info("默认管理员账户已存在");
        }
    }
    
    public Optional<User> login(String username, String password) {
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isPresent() && user.get().getPassword().equals(password)) {
            log.info("用户 {} 登录成功", username);
            return user;
        }
        log.warn("用户 {} 登录失败", username);
        return Optional.empty();
    }
}
