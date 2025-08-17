package dtos;

import fasterxml.jackson.annotation.JsonIgnoreProperties;
import fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ItemCategoryDTO {

    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    private List<ItemtDTO> items;


}
