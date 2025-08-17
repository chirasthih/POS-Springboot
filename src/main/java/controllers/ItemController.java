package controllers;


import dtos.ItemDTO;
import dtos.Response;
import services.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @PostMapping("/add")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Response> saveItem(
            @RequestParam("imageFile") MultipartFile imageFile,
            @RequestParam("name") String name,
            @RequestParam("sku") String sku,
            @RequestParam("price") BigDecimal price,
            @RequestParam("stockQuantity") Integer stockQuantity,
            @RequestParam("categoryId") Long categoryId,
            @RequestParam(value = "description", required = false) String description
    ) {
        ItemtDTO itemtDTO = new ItmtDTO();
      itemtDTO.setName(name);
        itemtDTO.setSku(sku);
        itemDTO.setPrice(price);
        itemDTO.setStockQuantity(stockQuantity);
        itemDTO.setCategoryId(categoryId);
        itemDTO.setDescription(description);

        return ResponseEntity.ok(itemService.saveItem(itemDTO, imageFile));

    }

    @PutMapping("/update")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Response> updateItem(
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "sku", required = false) String sku,
            @RequestParam(value = "price", required = false) BigDecimal price,
            @RequestParam(value = "stockQuantity", required = false) Integer stockQuantity,
            @RequestParam(value = "categoryId", required = false) Long categoryId,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam("itemId") Long itemId
    ) {
        ItemDTO itemDTO = new ItemDTO();
        itemDTO.setName(name);
        itemDTO.setSku(sku);
        itemDTO.setPrice(price);
        itemDTO.setItemId(itemId);
        itemDTO.setStockQuantity(stockQuantity);
        itemDTO.setCategoryId(categoryId);
        itemDTO.setDescription(description);

        return ResponseEntity.ok(itemService.updateItem(itemDTO, imageFile));

    }


    @GetMapping("/all")
    public ResponseEntity<Response> getAllItems() {
        return ResponseEntity.ok(itemService.getAllItem());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Response> getItemById(@PathVariable Long id) {
        return ResponseEntity.ok(itemService.getItemById(id));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Response> deleteItem(@PathVariable Long id) {
        return ResponseEntity.ok(itemService.deleteItem(id));
    }

    @GetMapping("/search")
    public ResponseEntity<Response> searchItem(@RequestParam String input) {
        return ResponseEntity.ok(itemService.searchItem(input));
    }


}
