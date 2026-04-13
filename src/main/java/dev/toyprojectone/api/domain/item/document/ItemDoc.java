package dev.toyprojectone.api.domain.item.document;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Map;

@Document(collection = "items")
public class ItemDoc {
    @Id private String id;
    @Indexed(unique = true) private Long itemId;
    /*// 핵심 필드는 분리 (검색/필터용)
    private String category;*/
    private Map<String, Object> details;
    @Version private Long version;
    @CreatedDate private Instant createdAt;
    @LastModifiedDate private Instant updatedAt;
    // LocalDateTime, Instant, OffsetDateTime 차이 확인핋요
    protected ItemDoc(){}
    public ItemDoc(Long itemId/*, String category*/, Map<String, Object> details) {
        this.itemId = itemId;
        //this.category = category;
        this.details = details;
    }

    // Getter
    public String getId() { return id; }
    public Long getItemId() { return itemId; }
    public Map<String, Object> getDetails() { return details; }

    // Setter
    public void updateDetails(Map<String, Object> details){
        this.details = details;
    }
}
