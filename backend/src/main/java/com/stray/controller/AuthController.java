package com.stray.controller;

import com.stray.dto.LoginRequest;
import com.stray.dto.LoginResponse;
import com.stray.dto.Result;
import com.stray.entity.User;
import com.stray.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    
    private final UserService userService;
    
    @PostMapping("/login")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        Optional<User> user = userService.login(request.getUsername(), request.getPassword());
        
        if (user.isPresent()) {
            String token = UUID.randomUUID().toString();
            LoginResponse response = new LoginResponse(user.get().getUsername(), token);
            return Result.success("登录成功", response);
        }
        
        return Result.error(401, "用户名或密码错误");
    }
}
