package com.bootfoodhub.repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bootfoodhub.entities.Restaurant;

public interface RestaurantRepository  extends JpaRepository<Restaurant, Integer>{
    // Testing DevTools restart
}
