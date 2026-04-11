package dev.toyprojectone.api.domain.item.service;

import com.mongodb.DuplicateKeyException;
import dev.toyprojectone.api.domain.item.document.ItemDoc;
import dev.toyprojectone.api.domain.item.dto.ItemRequestDTO;
import dev.toyprojectone.api.domain.item.entity.Item;
import dev.toyprojectone.api.domain.item.repository.ItemMongoRepository;
import dev.toyprojectone.api.domain.item.repository.ItemRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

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
    public void/*여기에 반환을 입력*/ saveInfo(/*여기에 입력을 입력*/){
        // DB 저장을 먼저

        // 몽고 저장을 트라이로

        // 예외 발생 시, 각 예외에 따른 내부용 로깅과 반환용 예외 설정

        // return ;
    }


    // 아이템 일부 수정 서비스

    // 아이템 삭제 서비스

    // 아이템 조회(목록)

    // 아이템 조회(단일)

/*
    @Transactional
    public ItemRequestDTO createItemInfo(ItemRequestDTO itemRequestDTO){
        Item item = itemRepository.save(
                new Item(
                        itemRequestDTO.name(),
                        itemRequestDTO.initStock(),
                        itemRequestDTO.initStock(),
                        itemRequestDTO.createdAt(),
                        itemRequestDTO.expiredAt()
                )
        );

        try{
            ItemDoc itemDoc = new ItemDoc();
            itemDoc.setItemId(item.getId());
            itemDoc.setDetails(itemRequestDTO.spec());

            itemMongoRepository.save(itemDoc);
        }
        catch(DuplicateKeyException de){
            log.error("이미 존재하는 정보");
            //throwx
        }
        catch(OptimisticLockingFailureException olfe){

        }
        catch(DataAccessException de){

        }

        return new ItemRequestDTO();
    }

 */
}
