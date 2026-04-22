package dev.toyprojectone.api.global.apply;

import org.springframework.scheduling.support.SimpleTriggerContext;

public enum StatusEnum {
    PENDING("신청 대기 중"),
    SUCCESS("신청 완료"),
    FAILED("신청 실패"),
    CANCELED("신청 취소");

    private final String description;

    StatusEnum(String description){
        this.description = description;
    }

    public String getDescription(){
        return description;
    }
}
