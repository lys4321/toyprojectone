package dev.toyprojectone.api.domain.item.service;

import dev.toyprojectone.api.domain.item.document.ItemDoc;
import dev.toyprojectone.api.domain.item.dto.RequestItemDTO;
import dev.toyprojectone.api.domain.item.dto.ResponseItemDTO;
import dev.toyprojectone.api.domain.item.entity.Item;
import dev.toyprojectone.api.domain.item.repository.ItemMongoRepository;
import dev.toyprojectone.api.domain.item.repository.ItemRepository;
import dev.toyprojectone.api.global.customException.CodeEnum;
import dev.toyprojectone.api.global.customException.CustomException;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ItemService {
    private static final Logger log = LoggerFactory.getLogger(ItemService.class);
    private final ItemRepository itemRepository;
    private final ItemMongoRepository itemMongoRepository;

    public ItemService(ItemRepository itemRepository, ItemMongoRepository itemMongoRepository) {
        this.itemRepository = itemRepository;
        this.itemMongoRepository = itemMongoRepository;
    }

    //

    // 아이템 생성 서비스
    @Transactional
    public void saveInfo(RequestItemDTO request){
        // DB 저장을 먼저
        Item item = itemRepository.save(
                new Item(
                        request.name(),
                        request.creator(),
                        request.init_stock(),
                        request.init_stock(),
                        request.expired_at()
                )
        );

        itemMongoRepository.save(new ItemDoc(item.getId(), request.spec()));
    }

    // 아이템 삭제 서비스
    @Transactional
    public void removeInfo(RequestItemDTO request){
        Item item = itemRepository.findById(request.id())
                .orElseThrow(() -> new CustomException(CodeEnum.DB_NOT_FOUND));

        itemRepository.delete(item);
        itemMongoRepository.deleteByItemId(request.id());
    }

    // 아이템 조회(단일)
    @Transactional(readOnly = true)
    // import org.springframework.transaction.annotation.Transactional;랑 자카르타 차이
    public ResponseItemDTO selectItemInfo(@Valid @RequestBody RequestItemDTO request){
        Item item = itemRepository.findById(request.id())
                .orElseThrow(() -> new CustomException(CodeEnum.DB_NOT_FOUND));

        ItemDoc itemDoc = itemMongoRepository.findByItemId(request.id());

        return ResponseItemDTO.from(item, itemDoc);
    }

    // 아이템 조회(목록)
    @Transactional(readOnly = true)
    public Page<ResponseItemDTO> selectItemInfoes(@Valid @RequestBody RequestItemDTO request, @PageableDefault(size = 10, sort = "created_at", direction = Sort.Direction.DESC) Pageable pageable){
        /// Querydsl????????
        Page<Item> items = itemRepository.findAll(pageable);

        List<Long> itemIds = items.getContent().stream()
                .map(Item::getId)
                .toList();

        List<ItemDoc> itemDocs = itemMongoRepository.findByItemIdIn(itemIds);

        Map<Long, ItemDoc> docMap = itemDocs.stream()
                .collect(Collectors.toMap(ItemDoc::getItemId, doc -> doc));

        return items.map(item ->
                ResponseItemDTO.from(item, docMap.getOrDefault(item.getId(), null)));
    }

}
