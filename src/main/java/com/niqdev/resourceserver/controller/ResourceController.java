package com.niqdev.resourceserver.controller;

import java.util.Map;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ResourceController {

    @GetMapping("/resource")
    public String getResource(@AuthenticationPrincipal Jwt jwt) {
        String username = jwt.getClaimAsString("sub");
        return "Hello " + username + ", this is a protected resource!";
    }
    
    @GetMapping("/debug")
    public Map<String, Object> debugJwt(@AuthenticationPrincipal Jwt jwt) {
        return jwt.getClaims(); // 可以看到所有 claim
    }
	
}
