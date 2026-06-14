package ua.opnu.service;

import ua.opnu.dto.EquipmentCategoryCreateRequest;
import ua.opnu.dto.EquipmentCategoryUpdateRequest;
import ua.opnu.dto.EquipmentCategoryResponse;
import ua.opnu.entity.EquipmentCategory;
import ua.opnu.exception.ResourceNotFoundException;
import ua.opnu.repository.EquipmentCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EquipmentCategoryService {

    @Autowired private EquipmentCategoryRepository categoryRepository;

    public EquipmentCategoryResponse createCategory(EquipmentCategoryCreateRequest request) {
        EquipmentCategory category = new EquipmentCategory(request.name(), request.description());
        return mapToResponse(categoryRepository.save(category));
    }

    public List<EquipmentCategoryResponse> getAllCategories() {
        return categoryRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public EquipmentCategoryResponse getCategoryById(Long id) {
        return categoryRepository.findById(id).map(this::mapToResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Категорію з ID " + id + " не знайдено"));
    }

    public EquipmentCategoryResponse updateCategory(Long id, EquipmentCategoryUpdateRequest request) {
        EquipmentCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Категорію з ID " + id + " не знайдено"));
        category.setName(request.name());
        category.setDescription(request.description());
        return mapToResponse(categoryRepository.save(category));
    }

    public void deleteCategory(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new ResourceNotFoundException("Категорію з ID " + id + " не знайдено");
        }
        categoryRepository.deleteById(id);
    }

    public EquipmentCategoryResponse mapToResponse(EquipmentCategory category) {
        return new EquipmentCategoryResponse(category.getId(), category.getName(), category.getDescription());
    }
}