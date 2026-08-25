package com.stray.service;

import com.stray.entity.StrayAnimal;
import com.stray.repository.StrayAnimalRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class StrayAnimalService {
    
    private final StrayAnimalRepository animalRepository;
    
    @PostConstruct
    @Transactional
    public void initDemoData() {
        if (animalRepository.count() == 0) {
            // 创建示例数据
            StrayAnimal animal1 = new StrayAnimal();
            animal1.setName("小白");
            animal1.setSpecies("猫");
            animal1.setAge(2);
            animal1.setGender("雄性");
            animal1.setColor("白色");
            animal1.setHealthStatus("健康");
            animal1.setLocation("公园东侧");
            animal1.setDescription("温顺的白色小猫，喜欢亲近人");
            animalRepository.save(animal1);
            
            StrayAnimal animal2 = new StrayAnimal();
            animal2.setName("大黄");
            animal2.setSpecies("狗");
            animal2.setAge(3);
            animal2.setGender("雄性");
            animal2.setColor("黄色");
            animal2.setHealthStatus("轻微外伤");
            animal2.setLocation("学校后门");
            animal2.setDescription("中型黄狗，较为警惕但不具攻击性");
            animalRepository.save(animal2);
            
            StrayAnimal animal3 = new StrayAnimal();
            animal3.setName("花花");
            animal3.setSpecies("猫");
            animal3.setAge(1);
            animal3.setGender("雌性");
            animal3.setColor("花色");
            animal3.setHealthStatus("健康");
            animal3.setLocation("小区花园");
            animal3.setDescription("活泼可爱的花猫，经常在花园玩耍");
            animalRepository.save(animal3);
            
            log.info("初始化示例数据完成，已添加 3 条流浪动物记录");
        } else {
            log.info("数据库中已存在流浪动物数据，跳过初始化");
        }
    }
    
    public List<StrayAnimal> getAllAnimals() {
        return animalRepository.findAll();
    }
    
    public Optional<StrayAnimal> getAnimalById(Long id) {
        return animalRepository.findById(id);
    }
    
    @Transactional
    public StrayAnimal createAnimal(StrayAnimal animal) {
        animal.setAdoptionStatus("available");
        StrayAnimal saved = animalRepository.save(animal);
        log.info("登记新的流浪动物: {}", saved.getName());
        return saved;
    }
    
    @Transactional
    public StrayAnimal markAdopted(StrayAnimal animal) {
        animal.setAdoptionStatus("adopted");
        StrayAnimal saved = animalRepository.save(animal);
        log.info("动物标记为已领养: ID={}, 名称={}", saved.getId(), saved.getName());
        return saved;
    }
    
    @Transactional
    public void deleteAnimal(Long id) {
        animalRepository.deleteById(id);
        log.info("删除流浪动物记录: ID={}", id);
    }
}
