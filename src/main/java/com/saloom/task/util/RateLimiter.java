package com.saloom.task.util;

import com.saloom.task.exception.AppException;
import redis.clients.jedis.Jedis;

public class RateLimiter {

    private static final int MAX_REQUESTS = 30;
    private static final int WINDOW_SECONDS = 10;

    public static void check(String identifier) {
        try (Jedis jedis = RedisUtil.getJedis()) {
            String key = "rate:" + identifier;
            long count = jedis.incr(key);
            if (count == 1L) {
                jedis.expire(key, WINDOW_SECONDS);
            }
            if (count > MAX_REQUESTS) {
                throw new AppException(429, "Too many requests, please slow down");
            }
        }
    }
}
