package dev.toyprojectone.api.domain.item.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "item")
public class Item {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "이름은 공백일 수 없습니다.")
    private String name;

    @NotNull
    @PositiveOrZero
    private Integer initStock;

    @NotNull
    @PositiveOrZero
    private Integer currStock;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createdAt;

    @Future(message = "만료일은 미래 날짜여야 합니다.")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime expiredAt;

    protected Item(){}

    public Item(String name, Integer initStock, Integer currStock, LocalDateTime createdAt, LocalDateTime expiredAt) {
        this.name = name;
        this.initStock = initStock;
        this.currStock = currStock;
        this.createdAt = createdAt;
        this.expiredAt = expiredAt;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public Integer getInitStock() { return initStock; }
    public Integer getCurrStock() { return currStock; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getExpiredAt() { return expiredAt; }
}
