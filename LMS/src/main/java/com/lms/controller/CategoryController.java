package com.lms.controller;

import com.lms.dto.CategoryDto;
import com.lms.dto.SuccessResponse;
import com.lms.entity.Category;
import com.lms.mapper.CategoryMapper;
import com.lms.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static com.lms.mapper.CategoryMapper.toCategoryDto;
import static com.lms.mapper.CategoryMapper.toEntity;

@RestController
@RequestMapping("/category")
@EnableMethodSecurity
@CrossOrigin(origins = {"http://localhost:5173", "http://lms-frontend", "http://lms-frontend:80"})
public class CategoryController {
       @Autowired
       private CategoryService categoryService;

       @PreAuthorize("hasRole('ADMIN')")
       @PostMapping("/addCategory")
       public ResponseEntity<SuccessResponse<CategoryDto>> addCategory(@Valid @RequestBody CategoryDto dto){
           Category category=toEntity(dto);
           Category c=categoryService.addCategory(category);
           CategoryDto finalDto=toCategoryDto(c);
           return new ResponseEntity<>(new SuccessResponse<CategoryDto>(HttpStatus.CREATED.value(),"Category added successfully!... from success response", finalDto),HttpStatus.CREATED);
       }

       @GetMapping("/getAllCategories")
       public ResponseEntity<SuccessResponse<List<CategoryDto>>> getAllCategories(){
           List<Category> list=categoryService.getAllCategories();
           List<CategoryDto> finalDtoList= list.stream()
                   .map(CategoryMapper:: toCategoryDto)
                   .collect(Collectors.toList());
           return new ResponseEntity<>(new SuccessResponse<List<CategoryDto>>(HttpStatus.OK.value(), "Categories fetched successfully!....from success response",finalDtoList),HttpStatus.OK);
       }

       @PreAuthorize("hasAnyRole('ADMIN','USER')")
       @GetMapping("/getCategoryById/{id}")
       public ResponseEntity<SuccessResponse<CategoryDto>> getCategoryById(@PathVariable int id){
           Category category =categoryService.getCategoryById(id);
           CategoryDto dto=toCategoryDto(category);
           return new ResponseEntity<>(new SuccessResponse<CategoryDto>(HttpStatus.OK.value(),"Category fetched successfully!....from success response",dto),HttpStatus.OK);
       }

       @PreAuthorize("hasAnyRole('ADMIN')")
       @DeleteMapping("/deleteById/{id}")
       public ResponseEntity<SuccessResponse<String>> deleteCategoryById(@PathVariable int id){
           categoryService.deleteCategoryById(id);
           return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.OK.value(), "Deleted successfully!... from success response","Category deleted with id : "+id),HttpStatus.OK);
       }
}
