package dev.toyprojectone.api.domain.item.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.Map;

public record ItemRequestDTO(
        Integer itemKey,

        @NotBlank(message = "상품명은 필수입니다.")
        String name,

        @NotNull
        @PositiveOrZero
        Integer initStock,

        @NotNull
        @PositiveOrZero
        Integer currStock,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime createdAt,

        @Future
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime expiredAt,

        @NotEmpty(message = "상세 내용은 최소 한 개 이상 필요합니다.")
        Map<String, Object> spec
){
        // 디비용

        // 몽고용

        // 레디스용
}
