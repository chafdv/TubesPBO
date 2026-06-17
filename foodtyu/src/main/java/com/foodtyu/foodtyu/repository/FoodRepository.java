package com.foodtyu.foodtyu.repository;

import com.foodtyu.foodtyu.entity.Food;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodRepository extends JpaRepository<Food, Long> {
}