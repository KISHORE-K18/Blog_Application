package com.project.Blog.Controller;

import com.project.Blog.Dto.CategoryDTO;
import com.project.Blog.Dto.CreateCategoryRequest;
import com.project.Blog.Mapper.CategoryMapper;
import com.project.Blog.Models.Category;
import com.project.Blog.Service.CategoryService;
import jakarta.persistence.GeneratedValue;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;
    private final CategoryMapper categoryMapper;

    @GetMapping()
    public ResponseEntity<List<CategoryDTO>> getCategories() {
            List<CategoryDTO> categories=categoryService.listCategories()
                    .stream().map(categoryMapper::toDTO).toList();

            return ResponseEntity.ok(categories);
    }

    @PostMapping
    public ResponseEntity<CategoryDTO> createCategory(@RequestBody CreateCategoryRequest createCategoryRequest) {

        Category categoryToCreate = categoryMapper.toEntity(createCategoryRequest);

        Category categoryServiceSaved = categoryService.createCategory(categoryToCreate);

        return new ResponseEntity<>(categoryMapper.toDTO(categoryServiceSaved), HttpStatus.CREATED);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable UUID id) {
            categoryService.deleteCategory(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
