package com.capestone.login.Service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class RedisRateLimiterService {

    private final RedisTemplate<String, Integer> redisTemplate;

    public RedisRateLimiterService(RedisTemplate<String, Integer> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public boolean isAllowed(String username, int limit, Duration duration) {
        String key = "login_attempts:" + username;
        Integer attempts = redisTemplate.opsForValue().get(key);

        if (attempts == null) {
            redisTemplate.opsForValue().set(key, 1, duration);
            return true;
        }

        if (attempts < limit) {
            redisTemplate.opsForValue().increment(key);
            return true;
        }

        return false;
    }
}
