package com.devika.foodcatalogue.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.devika.foodcatalogue.dto.FoodCataloguePageDto;
import com.devika.foodcatalogue.dto.FoodItemDto;
import com.devika.foodcatalogue.dto.RestaurantDto;
import com.devika.foodcatalogue.entity.FoodItem;
import com.devika.foodcatalogue.mapper.FoodCatalogueMapper;
import com.devika.foodcatalogue.repository.FoodCatalogueRepository;

@Service
public class FoodCatalogueService {

	@Autowired
	FoodCatalogueRepository foodCatalogueRepository;


    @Autowired
    RestTemplate restTemplate;
    
	public FoodItemDto addFoodItem(FoodItemDto FoodItemDto) {
		FoodItem FoodItemSaved = foodCatalogueRepository.save(FoodCatalogueMapper.INSTANCE.mapFoodItemDtoToFoodItem(FoodItemDto));
		return FoodCatalogueMapper.INSTANCE.mapFoodItemToFoodItemDto(FoodItemSaved);
	}

	
	 public FoodCataloguePageDto fetchFoodCataloguePageDetails(Integer restaurantId) {
	        List<FoodItem> foodItemList =  fetchFoodItemList(restaurantId);
	        RestaurantDto restaurant = fetchRestaurantDetailsFromRestaurantMS(restaurantId);
	        return createFoodCataloguePage(foodItemList, restaurant);
	    }

	    private FoodCataloguePageDto createFoodCataloguePage(List<FoodItem> foodItemList, RestaurantDto restaurant) {
	    	FoodCataloguePageDto foodCataloguePageDto = new FoodCataloguePageDto();
	    	foodCataloguePageDto.setFoodItemList(foodItemList);
	    	foodCataloguePageDto.setRestaurantDetails(restaurant);
	        return foodCataloguePageDto;
	    }

	    private RestaurantDto fetchRestaurantDetailsFromRestaurantMS(Integer restaurantId) {
	       return restTemplate.getForObject("http://RESTAURANT-SERVICE/restaurant/fetchRestaurant/"+restaurantId, RestaurantDto.class);
	    }

	    private List<FoodItem> fetchFoodItemList(Integer restaurantId) {
	        return foodCatalogueRepository.findByRestaurantId(restaurantId);
	    }


}
