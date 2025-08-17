package services;

import dtos.ItemCategoryDTO;
import dtos.Response;

public interface ItemCategoryService {

    Response createItemCategory(ItemCategoryDTO itemcategoryDTO);

    Response getAllItemCategories();

    Response getItemCategoryById(Long id);

    Response updateItemCategory(Long id, ItemCategoryDTO itemcategoryDTO);

    Response deleteItemCategory(Long id);
}
