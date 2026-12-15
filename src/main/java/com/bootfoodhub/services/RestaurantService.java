package com.bootfoodhub.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bootfoodhub.entities.Restaurant;
import com.bootfoodhub.repositry.RestaurantRepository;

@Service
public class RestaurantService {
    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public Restaurant saveRestaurant(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }
   

 public Restaurant updateRestaurant(int id, Restaurant restaurant) {
    restaurant.setId(id);
    return restaurantRepository.save(restaurant);
}
public void deleteRestaurant(int id) {
    restaurantRepository.deleteById(id);
}
}
