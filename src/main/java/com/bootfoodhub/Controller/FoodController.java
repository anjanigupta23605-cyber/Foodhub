package com.bootfoodhub.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bootfoodhub.entities.Food;
//import com.bootfoodhub.entities.Restaurant;
import com.bootfoodhub.services.FoodService;
//import com.bootfoodhub.services.RestaurantService;

@RestController
public class FoodController {
     private final FoodService foodService;

      public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    
    @PostMapping("/foods")
    public Food addFood(@RequestBody Food food) {
        return foodService.saveFood(food);
    }

     @GetMapping("/foods")
    public  List<Food> getAllFoods(){
        return foodService.getAllFoods();
    }
    @PutMapping("/foods/{id}")
    public Food updateFood(@PathVariable int id, @RequestBody Food food) {
        return foodService.updateFood(id, food);
    }

    // DELETE - Delete Food
    @DeleteMapping("/foods/{id}")
    public void deleteFood(@PathVariable int id) {
        foodService.deleteFood(id);
    }
}
