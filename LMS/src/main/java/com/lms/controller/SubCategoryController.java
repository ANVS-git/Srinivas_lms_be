package com.lms.controller;

import com.lms.dto.SubcategoryDto;
import com.lms.dto.SuccessResponse;
import com.lms.entity.Category;
import com.lms.entity.Subcategory;
import com.lms.mapper.SubCategoryMapper;
import com.lms.service.CategoryService;
import com.lms.service.SubcategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static com.lms.mapper.SubCategoryMapper.toDto;
import static com.lms.mapper.SubCategoryMapper.toEntity;

@RestController
@RequestMapping("/subcategory")
@EnableMethodSecurity
@CrossOrigin(origins = {"http://localhost:5173", "http://lms-frontend", "http://lms-frontend:80"})
public class SubCategoryController {
    @Autowired
    private SubcategoryService subcategoryService;

    @Autowired
    private CategoryService categoryService;

    @PreAuthorize("hasAnyRole('ADMIN')")
    @PostMapping("/addSubcategory")
    public ResponseEntity<SuccessResponse<SubcategoryDto>> addSubcategory(@Valid @RequestBody SubcategoryDto dto){
        Subcategory subcategory=toEntity(dto);
        // first dto is converting into entity and passing it to the service layer
        //Entity that is returning from service layer is now converted again into dto
        Category category = categoryService.getCategoryById(dto.getCategoryId());
        subcategory.setCategory(category);

        Subcategory sub=subcategoryService.addSubcategory(subcategory);
        SubcategoryDto finalDto=toDto(sub);
        return new ResponseEntity<>(new SuccessResponse<>(HttpStatus.CREATED.value(),"Sub category created successfully!... from success response",finalDto),HttpStatus.CREATED);
    }

    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/getSubcategoryById/{id}")
    public ResponseEntity<SuccessResponse<SubcategoryDto>> getSubcategoryById(@PathVariable int id){
        Subcategory subcategory=subcategoryService.getSubcategoryById(id);
        SubcategoryDto dto=toDto(subcategory);
        return new ResponseEntity<>(new SuccessResponse<SubcategoryDto>(HttpStatus.OK.value(), "Subcategory found successfully!... from success response",dto),HttpStatus.OK);
    }

    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @GetMapping("/getAllSubcategories")
    public ResponseEntity<SuccessResponse<List<SubcategoryDto>>> getAllSubcategories(){
        List<Subcategory> list=subcategoryService.getAllSubcategories();
        List<SubcategoryDto> finalDtoList=list.stream()
                .map(SubCategoryMapper:: toDto)
                .collect(Collectors.toList());
        return new ResponseEntity<>(new SuccessResponse<List<SubcategoryDto>>(HttpStatus.OK.value(), "Fetched successfully!... from success response",finalDtoList), HttpStatus.OK);
    }

    @GetMapping("/getByCategory/{categoryId}")
    public ResponseEntity<SuccessResponse<List<SubcategoryDto>>> getAllSubcategoriesByCategoryId(@PathVariable int categoryId) {
        List<Subcategory> subs = subcategoryService.getAllSubcategoriesByCategoryId(categoryId);
        List<SubcategoryDto> dtoList = subs.stream()
                .map(SubCategoryMapper::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(
                new SuccessResponse<>(HttpStatus.OK.value(), "Subcategories fetched by categoryId", dtoList)
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @DeleteMapping("/deleteById/{id}")
    public ResponseEntity<SuccessResponse<String>> deleteSubcategoryById(@PathVariable int id){
            subcategoryService.deleteSubcategoryById(id);
            return new ResponseEntity<>(new SuccessResponse<String>(HttpStatus.OK.value(),"deleted Successfully!...from success response","Subcategory deleted with id: "+id),HttpStatus.OK);
    }


}
