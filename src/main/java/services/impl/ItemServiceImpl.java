package services.impl;


import dtos.ItemDTO;
import dtos.Response;
import exceptions.NotFoundException;
import models.ItemCategory;
import models.Item;
import repositories.ItemCategoryRepository;
import repositories.ItemRepository;
import services.ItemService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final ModelMapper modelMapper;
    private final ItemCategoryRepository itemcategoryRepository;

    private static final String IMAGE_DIRECTORY = System.getProperty("user.dir") + "/item-images/";

    
    private static final String IMAGE_DIRECTORY_2 = "/Users/Acer/Documents/POS- React/public";

    @Override
    public Response saveItem(ItemDTO itemDTO, MultipartFile imageFile) {

        ItemCategory itemcategory = itemcategoryRepository.findById(itemDTO.getItemCategoryId())
                .orElseThrow(() -> new NotFoundException("Item Category Not Found"));

        Item itemToSave = Item.builder()
                .name(itemDTO.getName())
                .sku(itemDTO.getSku())
                .price(itemDTO.getPrice())
                .stockQuantity(itemDTO.getStockQuantity())
                .description(itemDTO.getDescription())
                .itemcategory(itemcategory)
                .build();

        if (imageFile != null && !imageFile.isEmpty()) {
            log.info("Image file exist");
 
            String imagePath = saveImage2(imageFile); 

            System.out.println("IMAGE URL IS: " + imagePath);
            productToSave.setImageUrl(imagePath);
        }

        
        itemRepository.save(itemToSave);

        return Response.builder()
                .status(200)
                .message("Item successfully saved")
                .build();
    }

    @Override
    public Response updateItem(ItemDTO itemDTO, MultipartFile imageFile) {

        
        Item existingItem = itemRepository.findById(itemDTO.getItemId())
                .orElseThrow(() -> new NotFoundException("Item Not Found"));

        
        if (imageFile != null && !imageFile.isEmpty()) {

            String imagePath = saveImage2(imageFile); 

            System.out.println("IMAGE URL IS: " + imagePath);
            existingProduct.setImageUrl(imagePath);
        }

        
        if (itemtDTO.getItemCategoryId() != null && itemDTO.getItemCategoryId() > 0) {
            ItemCategory itemcategory = itemcategoryRepository.findById(itemDTO.getItemCategoryId())
                    .orElseThrow(() -> new NotFoundException("Item Category Not Found"));
            existingItem.setItemCategory(itemcategory);
        }

        
        if (itemDTO.getName() != null && !itemDTO.getName().isBlank()) {
            existingItem.setName(itemDTO.getName());
        }

        if (itemDTO.getSku() != null && !itemDTO.getSku().isBlank()) {
            existingItem.setSku(itemDTO.getSku());
        }

        if (itemDTO.getDescription() != null && !itemDTO.getDescription().isBlank()) {
            existingItem.setDescription(itemDTO.getDescription());
        }

        if (itemDTO.getPrice() != null && itemDTO.getPrice().compareTo(BigDecimal.ZERO) >= 0) {
            existingItem.setPrice(itemDTO.getPrice());
        }

        if (itemDTO.getStockQuantity() != null && itemDTO.getStockQuantity() >= 0) {
            existingItem.setStockQuantity(itemDTO.getStockQuantity());
        }
        //update the product
        itemRepository.save(existingItem);

        //Build our response
        return Response.builder()
                .status(200)
                .message("Item Updated successfully")
                .build();


    }

    @Override
    public Response getAllItems() {

        List<Item> itemList = itemRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));

        List<ItemDTO> itemDTOList = modelMapper.map(itemList, new TypeToken<List<ItemDTO>>() {
        }.getType());

        return Response.builder()
                .status(200)
                .message("success")
                .items(itemDTOList)
                .build();
    }

    @Override
    public Response getItemById(Long id) {

        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Item Not Found"));

        return Response.builder()
                .status(200)
                .message("success")
                .item(modelMapper.map(item, ItemDTO.class))
                .build();
    }

    @Override
    public Response deleteItem(Long id) {

        itemRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Item Not Found"));

        itemRepository.deleteById(id);

        return Response.builder()
                .status(200)
                .message("Item Deleted successfully")
                .build();
    }

    @Override
    public Response searchItem(String input) {

        List<Item> item = itemRepository.findByNameContainingOrDescriptionContaining(input, input);

        if (items.isEmpty()) {
            throw new NotFoundException("Item Not Found");
        }

        List<ItemDTO> itemDTOList = modelMapper.map(items, new TypeToken<List<ItemDTO>>() {
        }.getType());

        return Response.builder()
                .status(200)
                .message("success")
                .items(itemDTOList)
                .build();
    }


    
    private String saveImage(MultipartFile imageFile) {
        
        if (!imageFile.getContentType().startsWith("image/") || imageFile.getSize() > 1024 * 1024 * 1024) {
            throw new IllegalArgumentException("Only image files under 1GIG is allowed");
        }

        
        File directory = new File(IMAGE_DIRECTORY);

        if (!directory.exists()) {
            directory.mkdir();
            log.info("Directory was created");
        }
        
        String uniqueFileName = UUID.randomUUID() + "_" + imageFile.getOriginalFilename();

        
        String imagePath = IMAGE_DIRECTORY + uniqueFileName;

        try {
            File destinationFile = new File(imagePath);
            imageFile.transferTo(destinationFile); 
        } catch (Exception e) {
            throw new IllegalArgumentException("Error saving Image: " + e.getMessage());
        }
        return imagePath;

    }

    
    private String saveImage2(MultipartFile imageFile) {
        
        if (!imageFile.getContentType().startsWith("image/") || imageFile.getSize() > 1024 * 1024 * 1024) {
            throw new IllegalArgumentException("Only image files under 1GIG is allowed");
        }

       
        File directory = new File(IMAGE_DIRECTORY_2);

        if (!directory.exists()) {
            directory.mkdir();
            log.info("Directory was created");
        }
        
        String uniqueFileName = UUID.randomUUID() + "_" + imageFile.getOriginalFilename();

        
        String imagePath = IMAGE_DIRECTORY_2 + uniqueFileName;

        try {
            File destinationFile = new File(imagePath);
            imageFile.transferTo(destinationFile); 
        } catch (Exception e) {
            throw new IllegalArgumentException("Error saving Image: " + e.getMessage());
        }
        return "items/"+uniqueFileName;


    }
}
