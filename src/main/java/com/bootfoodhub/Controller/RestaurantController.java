package com.bootfoodhub.Controller;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.bootfoodhub.entities.Restaurant;
import com.bootfoodhub.services.RestaurantService;

@RestController
public class RestaurantController {

    private final RestaurantService restaurantService;

    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @PostMapping("/restaurants")
    public Restaurant addRestaurant(@RequestBody Restaurant restaurant) {
        return restaurantService.saveRestaurant(restaurant);
    }

    @GetMapping("/restaurants")
    public  List<Restaurant> getAllRestaurants(){
        return restaurantService.getAllRestaurants();
    }

    @PutMapping("/restaurants/{id}")
    public Restaurant updateRestaurant(
        @PathVariable int id,
        @RequestBody Restaurant restaurant) {

    return restaurantService.updateRestaurant(id, restaurant);
}
@DeleteMapping("/restaurants/{id}")
public void deleteRestaurant(@PathVariable int id) {
    restaurantService.deleteRestaurant(id);
}
} 