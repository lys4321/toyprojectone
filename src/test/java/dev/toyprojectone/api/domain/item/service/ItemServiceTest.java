package dev.toyprojectone.api.domain.item.service;

import dev.toyprojectone.api.domain.item.document.ItemDoc;
import dev.toyprojectone.api.domain.item.dto.RequestItemDTO;
import dev.toyprojectone.api.domain.item.entity.Item;
import dev.toyprojectone.api.domain.item.repository.ItemMongoRepository;
import dev.toyprojectone.api.domain.item.repository.ItemRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
class ItemServiceTest {
    @Autowired
    private ItemService itemService;

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private ItemMongoRepository itemMongoRepository;

    @Test
    @DisplayName("상품 저장 시 RDB와 MongoDB에 데이터가 모두 정합성 있게 저장되어야 한다")
    void saveInfoIntegrationTest() {
        // 1. Given: 테스트 데이터 준비 (변수를 활용해 검증 시에도 사용)
        String name = "갤럭시 S24";
        String creator = "삼성전자";
        Integer stock = 100;
        Map<String, Object> spec = Map.of("color", "Black", "RAM", "16GB");

        RequestItemDTO request = new RequestItemDTO(
                1L,
                name,
                creator,
                stock,
                LocalDateTime.parse("2026-12-31T23:59:59"),
                spec
        );

        // 2. When: 서비스 로직 실행
        itemService.saveInfo(request);

        // 3. Then: 검증
        // 3-1. RDB 저장 확인
        Item savedItem = itemRepository.findAll().stream()
                .filter(i -> i.getName().equals(name)) // Given 데이터와 일치시켜야 함
                .findFirst()
                .orElseThrow(() -> new AssertionError("RDB에 데이터가 저장되지 않았습니다."));

        assertThat(savedItem.getCreator()).isEqualTo(creator);
        assertThat(savedItem.getInitStock()).isEqualTo(stock);

        // 3-2. MongoDB 저장 확인
        // RDB에서 생성된 실제 ID(savedItem.getId())를 기반으로 몽고디비 조회
        ItemDoc savedDoc = itemMongoRepository.findByItemId(savedItem.getId());

        assertThat(savedDoc).isNotNull();
        // DTO의 spec 맵이 ItemDoc의 details(또는 다른 필드)로 잘 변환되었는지 검증
        assertThat(savedDoc.getDetails()).containsAllEntriesOf(spec);

        System.out.println("저장된 MongoDB 데이터: " + savedDoc);
    }
}