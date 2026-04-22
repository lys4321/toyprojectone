package dev.toyprojectone.api.domain.apply.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record RequestApplyDTO(
        @NotBlank(message = "필수: 아이디") String id,
        //@NotBlank(message = "필수: 비밀번호") @Size(min = 8, message = "비밀번호는 최소 8자 이상이어야 합니다.")String pwd,
        @NotBlank(message = "필수: 이름") String name,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime apply_at,
        @NotNull(message = "필수: 대상 신청") @Positive Long ticket_id
){}