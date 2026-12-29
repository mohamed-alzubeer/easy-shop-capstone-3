package org.yearup.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.yearup.models.Order;
import org.yearup.models.User;
import org.yearup.service.OrderService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController  //makes this a REST API controller
@RequestMapping("/orders")  //sets the endpoint path
@CrossOrigin  //is a Spring Boot annotation that allows your frontend application to communicate with your backend API from a different origin (such as a different port or domain).
@PreAuthorize("isAuthenticated()") //requires the customer to be logged in

public class OrderController {

    private final OrderService orderService;
    private final UserService userService;

    public OrderController(OrderService orderService, UserService userService) {
        this.orderService = orderService;
        this.userService = userService;
    }

    //create post method--> POST http://localhost:8080/orders
    @PostMapping //handles POST requests
    public Order checkout(Principal principal) {
        //provides information about the logged-in customer by pass the principal
        //Get the currently logged-in username

        String username = principal.getName();

        //find the user by username
        User user = userService.getByUserName(username);

        //get the user by ID
        int userId = user.getId();

        //complete the checkout
        return orderService.createOrder(userId);
    }
}
