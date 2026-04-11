package dev.toyprojectone.api.domain.item.document;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Map;

@Document(collection = "items")
public class ItemDoc {
    @Id
    private String id;

    @Indexed(unique = true)
    private Long itemId;

    private Map<String, Object> details;

    @Version
    private Long version;

    @CreatedDate
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    // Getter
    public String getId() { return id; }
    public Long getItemId() { return itemId; }
    public Map<String, Object> getDetails() { return details; }

    // Setter
    public void setItemId(Long itemId) { this.itemId = itemId; }
    public void setDetails(Map<String, Object> details) { this.details = details; }
}
