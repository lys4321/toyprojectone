package dev.toyprojectone.api.domain.item.repository;

import dev.toyprojectone.api.domain.item.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    // 기본적인 save(), findById(), findAll(), delete()는 이미 포함
}
