package com.devika.foodcatalogue.dto;

import java.util.List;

import com.devika.foodcatalogue.entity.FoodItem;

public class FoodCataloguePageDto {

	private List<FoodItem> foodItemList;
	private RestaurantDto restaurantDetails;

	public List<FoodItem> getFoodItemList() {
		return foodItemList;
	}

	public void setFoodItemList(List<FoodItem> foodItemList) {
		this.foodItemList = foodItemList;
	}

	public RestaurantDto getRestaurantDetails() {
		return restaurantDetails;
	}

	public void setRestaurantDetails(RestaurantDto restaurantDetails) {
		this.restaurantDetails = restaurantDetails;
	}

}
