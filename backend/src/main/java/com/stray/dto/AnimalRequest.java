package com.stray.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AnimalRequest {
    @NotBlank(message = "动物名称不能为空")
    private String name;
    
    @NotBlank(message = "物种不能为空")
    private String species;
    
    private Integer age;
    
    private String gender;
    
    private String color;
    
    private String healthStatus;
    
    private String location;
    
    private String description;
}
