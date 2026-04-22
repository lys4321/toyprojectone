package dev.toyprojectone.api.domain.apply.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "apply")
public class Apply {
    @Id private String id;
    //private String pwd;
    @NotBlank @Column private String name;
    @Column(updatable = false, nullable = false) @CreatedDate private LocalDateTime create_at;
    @Column(nullable = false) @Future private LocalDateTime apply_at;
    @NotNull @Column private Long ticket_id;

    protected Apply(){}

    public Apply(String id, String name, LocalDateTime apply_at, Long ticket_id) {
        this.id = id;
        this.name = name;
        this.apply_at = apply_at;
        this.ticket_id = ticket_id;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public LocalDateTime getCreatedAt() { return create_at; }
    public LocalDateTime getApplyAt() { return apply_at; }
    public Long getTicketId() { return ticket_id; }
}
