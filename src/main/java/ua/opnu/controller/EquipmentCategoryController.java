package ua.opnu.controller;

import ua.opnu.dto.EquipmentCategoryCreateRequest;
import ua.opnu.dto.EquipmentCategoryUpdateRequest;
import ua.opnu.dto.EquipmentCategoryResponse;
import ua.opnu.service.EquipmentCategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipment-categories")
public class EquipmentCategoryController {

    @Autowired private EquipmentCategoryService categoryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EquipmentCategoryResponse createCategory(@Valid @RequestBody EquipmentCategoryCreateRequest request) {
        return categoryService.createCategory(request);
    }

    @GetMapping
    public List<EquipmentCategoryResponse> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/{id}")
    public EquipmentCategoryResponse getCategoryById(@PathVariable Long id) {
        return categoryService.getCategoryById(id);
    }

    @PutMapping("/{id}")
    public EquipmentCategoryResponse updateCategory(@PathVariable Long id, @Valid @RequestBody EquipmentCategoryUpdateRequest request) {
        return categoryService.updateCategory(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
    }
}