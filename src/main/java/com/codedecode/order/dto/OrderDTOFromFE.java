package com.codedecode.order.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class OrderDTOFromFE {

    private List<FoodItemDTO> foodItemList;
    private Integer userId;
    private Restaurant restaurant;

    public List<FoodItemDTO> getFoodItemList() {
        return foodItemList;
    }

    public void setFoodItemList(List<FoodItemDTO> foodItemList) {
        this.foodItemList = foodItemList;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }
}
