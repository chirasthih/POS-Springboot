package controllers;


import dtos.ItemCategoryDTO;
import dtos.Response;
import services.ItemCategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/itemcategories")
@RequiredArgsConstructor
public class ItemCategoryController {

    private final ItemCategoryService itemcategoryService;

    @PostMapping("/add")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Response> createItemCategory(@RequestBody @Valid ItemCategoryDTO itemcategoryDTO) {
        return ResponseEntity.ok(itemcategoryService.createItemCategory(itemcategoryDTO));
    }


    @GetMapping("/all")
    public ResponseEntity<Response> getAllItemCategories() {
        return ResponseEntity.ok(itemcategoryService.getAllItemCategories());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Response> getItemCategoryById(@PathVariable Long id) {
        return ResponseEntity.ok(itemcategoryService.getItemCategoryById(id));
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Response> updateUser(@PathVariable Long id, @RequestBody @Valid ItemCategoryDTO itemcategoryDTO) {
        return ResponseEntity.ok(itemcategoryService.updateItemCategory(id, itemcategoryDTO));
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasAuthority('ADMIN')")
    public ResponseEntity<Response> deleteItemCategory(@PathVariable Long id) {
        return ResponseEntity.ok(itemcategoryService.deleteItemCategory(id));
    }


}
