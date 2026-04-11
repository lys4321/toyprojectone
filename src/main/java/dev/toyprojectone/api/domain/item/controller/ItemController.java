package dev.toyprojectone.api.domain.item.controller;

import dev.toyprojectone.api.domain.item.service.ItemService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.filter.OncePerRequestFilter;

@RestController
@RequestMapping("/api/supplier")
public class ItemController {
    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }
    //@GetMapping : 리소스 조회
    //@PostMapping : 리소스 생성
    //@PutMapping : 리소스 전체 수정
    //@PatchMapping : 리소스 일부 수정

    //@DeleteMapping : 리소스 전체 삭제

    // 아이템 생성
    public void/*여기에 반환을 입력*/ createItem(/*여기에 입력을 입력*/){

        // DB + mongo 결합 트랜잭션을 위해 하나의 서비스로
        //
        // 1. 필터 진입 시점과 탈출 시점의 시간을 측정해 오래걸린 요청은 WARN 로그 남기기
        // 2. 트래픽 관측을 위한 Trace Id 발급
        // 3. 페이로드 크기를 체크
        // 4. 개인이 여러 번 신청하기를 방지

        // 필ㅇ터는 들어올 때 나올때 둘다? 인지> 조사필요

        // return ;
    }
    // 아이템 일부 수정

    // 아이템 삭제

    // 아이템 조회(목록)

    // 아이템 조회(단일)




}
