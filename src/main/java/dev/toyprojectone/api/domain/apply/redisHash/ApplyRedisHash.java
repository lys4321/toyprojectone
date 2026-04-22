package dev.toyprojectone.api.domain.apply.redisHash;

import dev.toyprojectone.api.global.apply.StatusEnum;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.time.LocalDateTime;

@RedisHash(value = "apply", timeToLive = 300)
public class ApplyRedisHash {
    @Id private String id;
    private String userId;
    private LocalDateTime appliedAt;
    private StatusEnum status;

    protected ApplyRedisHash(){}

    public ApplyRedisHash(String id, String userId, LocalDateTime appliedAt, StatusEnum status) {
        this.id = id;
        this.userId = userId;
        this.appliedAt = appliedAt;
        this.status = status;
    }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public LocalDateTime getAppliedAt() { return appliedAt; }
    public StatusEnum getStatus() { return status; }
}
