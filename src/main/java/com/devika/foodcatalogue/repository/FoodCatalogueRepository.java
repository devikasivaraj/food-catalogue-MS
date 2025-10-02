package com.devika.foodcatalogue.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.devika.foodcatalogue.entity.FoodItem;

@Repository
public interface FoodCatalogueRepository extends JpaRepository<FoodItem, Integer> {

	List<FoodItem> findByRestaurantId(Integer restaurantId);

}
