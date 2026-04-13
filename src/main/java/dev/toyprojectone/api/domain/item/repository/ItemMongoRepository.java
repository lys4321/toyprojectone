package dev.toyprojectone.api.domain.item.repository;

import dev.toyprojectone.api.domain.item.document.ItemDoc;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ItemMongoRepository extends MongoRepository<ItemDoc, String> {
    void deleteByItemId(Long itemId);

    ItemDoc findByItemId(Long itemId);

    List<ItemDoc> findByItemIdIn(List<Long> itemIds);
}
