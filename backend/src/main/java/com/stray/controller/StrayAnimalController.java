package com.stray.controller;

import com.stray.dto.AnimalRequest;
import com.stray.dto.Result;
import com.stray.entity.StrayAnimal;
import com.stray.service.StrayAnimalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Result<Void>> deleteAnimal(@PathVariable Long id) {
        try {
            animalService.deleteAnimal(id);
            return ResponseEntity.ok(Result.success("删除成功", null));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Result.error(404, e.getMessage()));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Result.error(400, e.getMessage()));
        }
    }

    @PutMapping("/{id}/mark-adopted")
    public ResponseEntity<Result<StrayAnimal>> markAsAdopted(@PathVariable Long id) {
        try {
            StrayAnimal animal = animalService.markAsAdopted(id);
            return ResponseEntity.ok(Result.success("标记已领养成功", animal));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Result.error(404, e.getMessage()));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Result.error(400, e.getMessage()));
        }
    }
}
