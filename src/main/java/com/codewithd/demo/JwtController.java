package com.codewithd.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/jwt")
public class JwtController {

    private final JwtUtil jwtUtil;

    public JwtController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @PostMapping
    public Map<String, String> jwt(@RequestBody User user) {
        Map<String, String> map = new HashMap<>();

        if (user.getName() == null || user.getName().isBlank()) {
            map.put("error", "name is required");
            return map;
        }

        String token = jwtUtil.generateToken(user.getName());
        map.put("token", token);
        return map;
    }
}