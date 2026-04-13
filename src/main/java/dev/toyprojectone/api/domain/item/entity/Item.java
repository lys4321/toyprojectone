package dev.toyprojectone.api.domain.item.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "item")
public class Item {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank @Column(nullable = false) private String name;
    @NotNull @Column(updatable = false, nullable = false) private String creator;
    @NotNull @Positive @Column(updatable = false, nullable = false) private Integer initStock;
    @NotNull @PositiveOrZero @Column(nullable = false) private Integer currStock;
    @Column(updatable = false, nullable = false) @CreatedDate private LocalDateTime createdAt;
    @Column(nullable = false) @Future private LocalDateTime expiredAt;

    protected Item() {}

    public Item(String name, String creator, Integer initStock, Integer currStock, LocalDateTime expiredAt) {
        this.name = name;
        this.creator = creator;
        this.initStock = initStock;
        this.currStock = initStock; // 초기 생성 시 현재 재고는 초기 재고와 동일하게 설정
        this.expiredAt = expiredAt;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCreator() {
        return creator;
    }

    public Integer getInitStock() {
        return initStock;
    }

    public Integer getCurrStock() {
        return currStock;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getExpiredAt() {
        return expiredAt;
    }
}
