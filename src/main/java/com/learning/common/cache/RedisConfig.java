package com.learning.common.cache;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.repository.configuration.EnableRedisRepositories;
import org.springframework.data.redis.serializer.GenericToStringSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

    /**
     * Configures and provides a RedisTemplate bean.
     * This bean is used for interacting with Redis.
     * It sets up serializers for keys and values to ensure proper data storage and retrieval.
     * @param connectionFactory The RedisConnectionFactory provided by Spring Boot.
     * @return A configured RedisTemplate instance.
     */
    @Bean
    public RedisTemplate<String, String> redisTemplate(RedisConnectionFactory connectionFactory) {
        RedisTemplate<String, String> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);
        // Use StringRedisSerializer for keys to ensure they are human-readable strings
        template.setKeySerializer(new StringRedisSerializer());
        // Use GenericToStringSerializer for values, converting objects to their string representation
        template.setValueSerializer(new GenericToStringSerializer<>(Object.class));
        template.setHashKeySerializer(new StringRedisSerializer());
        template.setHashValueSerializer(new GenericToStringSerializer<>(Object.class));
        return template;
    }
}
