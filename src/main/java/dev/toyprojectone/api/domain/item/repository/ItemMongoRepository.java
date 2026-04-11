package dev.toyprojectone.api.domain.item.repository;

import dev.toyprojectone.api.domain.item.document.ItemDoc;
import dev.toyprojectone.api.domain.item.entity.Item;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface ItemMongoRepository extends MongoRepository<ItemDoc, String> {
    //Optional<ItemDoc> findByItemId(Long itemId);
}
