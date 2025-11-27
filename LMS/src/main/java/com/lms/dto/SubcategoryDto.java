package com.lms.dto;

import lombok.Data;
import java.util.List;

@Data
public class SubcategoryDto {
    private int id;
    private String name;
    private int categoryId;
}
