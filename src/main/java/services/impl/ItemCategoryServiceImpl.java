package services.impl;


import dtos.ItemCategoryDTO;
import dtos.Response;
import exceptions.NotFoundException;
import models.ItemCategory;
import repositories.ItemCategoryRepository;
import services.ItemCategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ItemCategoryServiceImpl implements ItemCategoryService {

    private final ItemCategoryRepository itemcategoryRepository;
    private final ModelMapper modelMapper;


    @Override
    public Response createItemCategory(ItemCategoryDTO itemcategoryDTO) {

        ItemCategory itemcategoryToSave = modelMapper.map(itemcategoryDTO, ItemCategory.class);

        itemcategoryRepository.save(itemcategoryToSave);

        return Response.builder()
                .status(200)
                .message("Item Category Saved Successfully")
                .build();

    }

    @Override
    public Response getAllItemCategories() {
        List<ItemCategory> itemcategories = itemcategoryRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));

        itemcategories.forEach(itemcategory -> itemcategory.setItem(null));

        List<ItemCategoryDTO> itemcategoryDTOList = modelMapper.map(itemcategories, new TypeToken<List<ItemCategoryDTO>>() {
        }.getType());

        return Response.builder()
                .status(200)
                .message("success")
                .itemcategories(itemcategoryDTOList)
                .build();
    }

    @Override
    public Response getItemCategoryById(Long id) {

        Category itemcategory = itemcategoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Item Category Not Found"));

        ItemCategoryDTO itemcategoryDTO = modelMapper.map(itemcategory, ItemCategoryDTO.class);

        return Response.builder()
                .status(200)
                .message("success")
                .itemcategory(itemcategoryDTO)
                .build();
    }

    @Override
    public Response updateItemCategory(Long id, ItemCategoryDTO itemcategoryDTO) {

        ItemCategory existingItemCategory = itemcategoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Item Category Not Found"));

        existingItemCategory.setName(itemcategoryDTO.getName());

        itemcategoryRepository.save(existingItemCategory);

        return Response.builder()
                .status(200)
                .message("Item Category Was Successfully Updated")
                .build();

    }

    @Override
    public Response deleteItemCategory(Long id) {

        itemcategoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Item Category Not Found"));

        itemcategoryRepository.deleteById(id);

        return Response.builder()
                .status(200)
                .message("Item Category Was Successfully Deleted")
                .build();
    }
}
