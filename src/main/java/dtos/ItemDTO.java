package dtos;

import fasterxml.jackson.annotation.JsonIgnoreProperties;
import fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ItemDTO {

    private Long id;

    private Long itemcategoryId;
    private Long itemId;
   

    private String name;

    private String sku;

    private BigDecimal price;

    private Integer stockQuantity;

    private String description;
    private LocalDateTime expiryDate;
    private String imageUrl;

    private LocalDateTime createdAt;


}
