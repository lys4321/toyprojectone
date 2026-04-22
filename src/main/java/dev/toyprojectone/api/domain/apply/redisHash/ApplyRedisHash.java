package dev.toyprojectone.api.domain.apply.redisHash;

import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.time.LocalDateTime;

@RedisHash(value = "apply", timeToLive = 300)
public class ApplyRedisHash {
    @Id private String id;
    private String userId;
    private LocalDateTime createAt;
    private LocalDateTime appliedAt;
    private String status;

    protected ApplyRedisHash(){}

    public ApplyRedisHash(String id, String userId, LocalDateTime requestTime) {
        this.userId = id;
        this.userId = userId;
        this.requestTime = requestTime;
    }
}
