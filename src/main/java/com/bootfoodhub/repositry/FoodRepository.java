package com.bootfoodhub.repositry;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bootfoodhub.entities.Food;

public interface FoodRepository extends JpaRepository<Food, Integer> {

}