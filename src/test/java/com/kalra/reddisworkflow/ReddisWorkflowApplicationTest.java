package com.kalra.reddisworkflow;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;


class ReddisWorkflowApplicationTest {
    Logger LOG = LoggerFactory.getLogger(ReddisWorkflowApplicationTest.class);

    @Test
    void testReddisServer() {

        RedisStandaloneConfiguration configuration = new RedisStandaloneConfiguration("localhost");
        configuration.setPassword("root");
        LettuceConnectionFactory factory = new LettuceConnectionFactory(configuration);
        factory.afterPropertiesSet();


        RedisTemplate<String, String> template = new RedisTemplate<>();
        template.setDefaultSerializer(StringRedisSerializer.UTF_8);
        template.afterPropertiesSet();

        template.opsForValue().set("foo", "bar");

        LOG.info("Value at foo:" + template.opsForValue().get("foo"));

        factory.destroy();

    }

}