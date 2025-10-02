package com.devika.foodcatalogue.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import com.devika.foodcatalogue.dto.FoodItemDto;
import com.devika.foodcatalogue.entity.FoodItem;

@Mapper
public interface FoodCatalogueMapper {

	FoodCatalogueMapper INSTANCE = Mappers.getMapper(FoodCatalogueMapper.class);

	FoodItem mapFoodItemDtoToFoodItem(FoodItemDto userDto);

	FoodItemDto mapFoodItemToFoodItemDto(FoodItem user);

}
