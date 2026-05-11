package com.saloom.task.util;

import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;

public class RedisUtil {

    private static final JedisPool pool;

    static {
        JedisPoolConfig config = new JedisPoolConfig();
        config.setMaxTotal(32);
        config.setMaxIdle(8);
        config.setMinIdle(2);
        pool = new JedisPool(config, "localhost", 6379);
    }

    public static Jedis getJedis() {
        return pool.getResource();
    }
}
