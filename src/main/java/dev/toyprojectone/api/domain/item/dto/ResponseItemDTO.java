package dev.toyprojectone.api.domain.item.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.NullNode;
import dev.toyprojectone.api.domain.item.document.ItemDoc;
import dev.toyprojectone.api.domain.item.entity.Item;

import javax.swing.plaf.InsetsUIResource;
import java.lang.invoke.TypeDescriptor;
import java.time.LocalDateTime;
import java.util.Locale;

public class ResponseItemDTO {
    private final Long id;
    private final String name;
    private final String creator;
    private final Integer initStock;
    private final Integer currStock;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss") private final LocalDateTime createdAt;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss") private final LocalDateTime expiredAt;
    private final JsonNode spec;

    private ResponseItemDTO(Item item, ItemDoc itemDoc){
        this.id = item.getId();
        this.name = item.getName();
        this.creator = item.getCreator();
        this.initStock = item.getInitStock();
        this.currStock = item.getCurrStock();
        this.createdAt = item.getCreatedAt();
        this.expiredAt = item.getExpiredAt();

        ObjectMapper mapper = new ObjectMapper();
        //??valueToTree
        this.spec = (itemDoc != null) ? mapper.valueToTree(itemDoc.getDetails()) : null;
    }

    public static ResponseItemDTO from(Item item, ItemDoc itemDoc){
        return new ResponseItemDTO(item, itemDoc);
    }

    //JsonNode가 뭔지 그리고 그밖에 처리법도 재조사필요
    // from 이 뭐냐
    // 왜 얘는 private 인지
    // immutable DTO ???????
    // static
}
