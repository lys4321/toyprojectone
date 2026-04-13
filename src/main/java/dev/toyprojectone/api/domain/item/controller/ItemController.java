package dev.toyprojectone.api.domain.item.controller;

import dev.toyprojectone.api.domain.item.dto.RequestItemDTO;
import dev.toyprojectone.api.domain.item.dto.ResponseItemDTO;
import dev.toyprojectone.api.domain.item.repository.ItemRepository;
import dev.toyprojectone.api.domain.item.service.ItemService;
import dev.toyprojectone.api.global.dto.ResponseDTO;
import io.lettuce.core.dynamic.annotation.Value;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.filter.OncePerRequestFilter;

@RestController
@RequestMapping("/api")
public class ItemController {
    private final ItemService itemService;

    public ItemController(ItemService itemService, ItemRepository itemRepository) {
        this.itemService = itemService;
    }

    //@GetMapping : 리소스 조회
    //@PostMapping : 리소스 생성
    //@PutMapping : 리소스 전체 수정
    //@PatchMapping : 리소스 일부 수정
    //@DeleteMapping : 리소스 전체 삭제

    // @RequestBody → JSON을 객체로 변환

    // 아이템 생성
    @PostMapping("/supplier/item")
    public ResponseEntity<ResponseDTO<Void>> createItem(@Valid @RequestBody RequestItemDTO request){
        itemService.saveInfo(request);

        return ResponseEntity.ok(ResponseDTO.success("상품 정보 저장 완료", null));
    }

    // 아이템 삭제
    @DeleteMapping("/supplier/item")
    public ResponseEntity<ResponseDTO<Void>> deleteItem(@Valid @RequestBody RequestItemDTO request){
        itemService.removeInfo(request);

        return ResponseEntity.ok(ResponseDTO.success("상품 정보 삭제 완료", null));
    }

    // 아이템 조회(단일)
    @GetMapping("/item/{id}")
    public ResponseEntity<ResponseDTO<ResponseItemDTO>> selectItem(@Valid RequestItemDTO request, @PathVariable Long id){
        ResponseItemDTO response = itemService.selectItemInfo(request);
        return ResponseEntity.ok(ResponseDTO.success("선택한 1개의 항목에 대한 데이터", response));
    }

    // 아이템 조회(목록)
    @GetMapping("/items")
    public ResponseEntity<ResponseDTO<Page<ResponseItemDTO>>> selectItemInfoes(@Valid RequestItemDTO request, @PageableDefault(size = 10) Pageable pageable){
        Page<ResponseItemDTO> response = itemService.selectItemInfoes(request, pageable);

        return ResponseEntity.ok(ResponseDTO.success("10개의 아이템이 대한 데이터", response));
    }
}
