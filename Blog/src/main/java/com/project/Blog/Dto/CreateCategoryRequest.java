package com.project.Blog.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateCategoryRequest {

    @NotBlank(message = "Category name is required")
    @Size(min=2,max=50,message = "Category must be between {min} and {max} characters")
    @Pattern(regexp = "^[\\w\\s-]+$",message = "Category name can  only contain Letters,numbers,spaces,")
    private String name;

}
