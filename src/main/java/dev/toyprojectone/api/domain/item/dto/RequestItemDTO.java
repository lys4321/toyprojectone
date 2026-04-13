package dev.toyprojectone.api.domain.item.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;
import java.util.Map;

public record RequestItemDTO(
        // @ 에 대해 조사 필요하다.
        // 한개에 속한 여러 @에 메세지를 여러개 넣는다면?
        @Positive Long id,
        @NotBlank(message = "필수: 상품명") String name,
        @NotBlank(message = "필수: 제조자명") String creator,
        @NotNull @Positive(message = "필수: 초기 재고") Integer init_stock,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss") @Future(message = "필수: 만료일은 현재보다 미래") LocalDateTime expired_at,
        @NotEmpty(message = "필수: 상세 정보") Map<String, Object> spec
){}
