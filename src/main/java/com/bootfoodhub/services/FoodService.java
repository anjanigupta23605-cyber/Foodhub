package com.bootfoodhub.services;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bootfoodhub.entities.Food;
import com.bootfoodhub.entities.Restaurant;
import com.bootfoodhub.repositry.FoodRepository;


@Service
public class FoodService {
    private final FoodRepository foodRepository;
    public FoodService(FoodRepository foodRepository) {
    this.foodRepository = foodRepository;
    }

    public Food  saveFood(Food food){
        return foodRepository.save(food);
    }
     public List<Food> getAllFoods() {
        return foodRepository.findAll();
    }

    public Food updateFood(int id, Food food) {
    food.setId(id);
    return foodRepository.save(food);
}
public void deleteFood(int id) {
    foodRepository.deleteById(id);
}

}
