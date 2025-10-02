package com.devika.foodcatalogue.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devika.foodcatalogue.Service.FoodCatalogueService;
import com.devika.foodcatalogue.dto.FoodCataloguePageDto;
import com.devika.foodcatalogue.dto.FoodItemDto;

@RestController
@RequestMapping("/foodCatalogue")
public class FoodCatalogueController {

	@Autowired
	FoodCatalogueService foodCatalogueService;
	
	@PostMapping("/addFoodItem")
	public ResponseEntity<FoodItemDto> addFoodItem(@RequestBody FoodItemDto foodItemDto){
		FoodItemDto userDtoSaved=foodCatalogueService.addFoodItem(foodItemDto);
		return new ResponseEntity<>(userDtoSaved,HttpStatus.CREATED);
	}
	
	 @GetMapping("/fetchRestaurantAndFoodItemsById/{restaurantId}")
	    public ResponseEntity<FoodCataloguePageDto> fetchRestauDetailsWithFoodMenu(@PathVariable Integer restaurantId){
		 FoodCataloguePageDto foodCataloguePage = foodCatalogueService.fetchFoodCataloguePageDetails(restaurantId);
	        return new ResponseEntity<>(foodCataloguePage, HttpStatus.OK);


	    }
}
