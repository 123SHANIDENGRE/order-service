package com.codedecode.order.entity;

import com.codedecode.order.dto.FoodItemDTO;
import com.codedecode.order.dto.Restaurant;
import com.codedecode.order.dto.UserDTO;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;



@Document("order")
public class Order {

    private Integer orderId;
    private List<FoodItemDTO> foodItemList;
    private Restaurant  restaurant;
    private UserDTO  userDTO;

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public List<FoodItemDTO> getFoodItemList() {
        return foodItemList;
    }

    public void setFoodItemList(List<FoodItemDTO> foodItemList) {
        this.foodItemList = foodItemList;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public UserDTO getUserDTO() {
        return userDTO;
    }

    public void setUserDTO(UserDTO userDTO) {
        this.userDTO = userDTO;
    }

    public Order(Integer orderId, List<FoodItemDTO> foodItemList, Restaurant restaurant, UserDTO userDTO) {
        this.orderId = orderId;
        this.foodItemList = foodItemList;
        this.restaurant = restaurant;
        this.userDTO = userDTO;
    }
}
