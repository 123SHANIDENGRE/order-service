package com.codedecode.order.service;

import com.codedecode.order.dto.OrderDTO;
import com.codedecode.order.dto.OrderDTOFromFE;
import com.codedecode.order.dto.UserDTO;
import com.codedecode.order.entity.Order;
import com.codedecode.order.mapper.OrderMapper;
import com.codedecode.order.repository.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private SequenceGenerator sequenceGenerator;

    public OrderDTO saveInDb(OrderDTOFromFE orderDetails) {
       Integer newOrderId= sequenceGenerator.generateNextOrderId();
            UserDTO  userDTO=fetchUserDetailsFromUserId(orderDetails.getUserId());
        Order orderToBeSaved=new Order(newOrderId,orderDetails.getFoodItemList(),orderDetails.getRestaurant(),userDTO);
        orderRepo.save(orderToBeSaved);
         return OrderMapper.INSTANCE.mapOrderTOOrderDTO(orderToBeSaved);

    }

    private UserDTO fetchUserDetailsFromUserId(Integer userId) {
       return  restTemplate.getForObject("http://USER-SERVICE/user/fetchUserById/"+userId,UserDTO.class);

    }
}
