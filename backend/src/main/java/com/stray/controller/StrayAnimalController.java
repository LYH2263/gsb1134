package com.stray.controller;

import com.stray.dto.AnimalRequest;
import com.stray.dto.Result;
import com.stray.entity.StrayAnimal;
import com.stray.service.StrayAnimalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/animals")
@RequiredArgsConstructor
public class StrayAnimalController {
    
    private final StrayAnimalService animalService;
    
    @GetMapping
    public Result<List<StrayAnimal>> getAllAnimals() {
        List<StrayAnimal> animals = animalService.getAllAnimals();
        return Result.success(animals);
    }
    
    @GetMapping("/{id}")
    public Result<StrayAnimal> getAnimalById(@PathVariable Long id) {
        return animalService.getAnimalById(id)
                .map(Result::success)
                .orElse(Result.error("未找到该动物记录"));
    }
    
    @PostMapping
    public Result<StrayAnimal> createAnimal(@Valid @RequestBody AnimalRequest request) {
        StrayAnimal animal = new StrayAnimal();
        BeanUtils.copyProperties(request, animal);
        StrayAnimal saved = animalService.createAnimal(animal);
        return Result.success("登记成功", saved);
    }
    
    @PutMapping("/{id}/mark-adopted")
    public Result<StrayAnimal> markAdopted(@PathVariable Long id) {
        return animalService.getAnimalById(id)
                .map(animal -> {
                    if ("adopted".equals(animal.getAdoptionStatus())) {
                        return Result.<StrayAnimal>error("该动物已是已领养状态，领养状态不可回退");
                    }
                    return Result.success("标记领养成功", animalService.markAdopted(animal));
                })
                .orElse(Result.error("未找到该动物记录"));
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteAnimal(@PathVariable Long id) {
        return animalService.getAnimalById(id)
                .map(animal -> {
                    if ("adopted".equals(animal.getAdoptionStatus())) {
                        return Result.<Void>error("该动物已被领养，禁止删除其记录");
                    }
                    animalService.deleteAnimal(id);
                    return Result.<Void>success("删除成功", null);
                })
                .orElse(Result.error("未找到该动物记录"));
    }
}
