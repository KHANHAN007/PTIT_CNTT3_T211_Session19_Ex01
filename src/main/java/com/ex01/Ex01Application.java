package com.ex01;

import io.jsonwebtoken.Claims;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.ex01.TokenService;

import java.util.Date;

@SpringBootApplication
public class Ex01Application {
    public static void main(String[] args) {
        TokenService tokenService = new com.ex01.TokenService();

        String token = tokenService.generateAccessToken("user01");

        Claims claims = tokenService.getClaims(token);

        Date issuedAt = claims.getIssuedAt();
        Date expiration = claims.getExpiration();

        long durationMs = expiration.getTime() - issuedAt.getTime();

        System.out.println("Token:");
        System.out.println(token);

        System.out.println("Thời gian tạo token: " + issuedAt);
        System.out.println("Thời gian hết hạn token: " + expiration);

        System.out.println("Thời gian sống theo mili giây: " + durationMs);
        System.out.println("Thời gian sống theo phút: " + durationMs / 1000 / 60);

        System.out.println("Token hiện tại hợp lệ không? " + tokenService.validateToken(token));
    }
}
