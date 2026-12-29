package org.yearup.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import org.yearup.models.Order;
import org.yearup.models.OrderLineItem;
import org.yearup.models.Profile;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.OrderRepository;
import org.yearup.repository.OrderLineItemRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class OrderService
{
    private final OrderRepository orderRepository;
    private final OrderLineItemRepository orderLineItemRepository;
    private final ShoppingCartService shoppingCartService;
    private final ProfileService profileService;

    public OrderService(OrderRepository orderRepository,
                        OrderLineItemRepository orderLineItemRepository,
                        ShoppingCartService shoppingCartService,
                        ProfileService profileService)
    {
        this.orderRepository = orderRepository;
        this.orderLineItemRepository = orderLineItemRepository;
        this.shoppingCartService = shoppingCartService;
        this.profileService = profileService;
    }

    @Transactional
    public Order createOrder(int userId)
    {
        // Get the customer's shopping cart
        ShoppingCart shoppingCart = shoppingCartService.getByUserId(userId);

        if (shoppingCart.getItems().isEmpty())
        {
            throw new IllegalStateException("Shopping cart is empty.");
        }

        // Get the customer's profile
        Profile profile = profileService.getByUserId(userId);

        if (profile == null)
        {
            throw new IllegalStateException("Customer profile not found.");
        }

        // Create a new order
        Order order = new Order();

        order.setUserId(userId);
        order.setDate(LocalDateTime.now());
        order.setAddress(profile.getAddress());
        order.setCity(profile.getCity());
        order.setState(profile.getState());
        order.setZip(profile.getZip());
        order.setShippingAmount(BigDecimal.ZERO);

        // Save the order
        Order savedOrder = orderRepository.save(order);

        // Create order line items for each product
        for (ShoppingCartItem shoppingCartItem : shoppingCart.getItems().values())
        {
            OrderLineItem orderLineItem = new OrderLineItem();

            orderLineItem.setOrderId(savedOrder.getOrderId());
            orderLineItem.setProductId(shoppingCartItem.getProductId());
            orderLineItem.setSalesPrice(shoppingCartItem.getProduct().getPrice());
            orderLineItem.setQuantity(shoppingCartItem.getQuantity());
            orderLineItem.setDiscount(shoppingCartItem.getDiscountPercent());

            // Save the order line item
            orderLineItemRepository.save(orderLineItem);
        }

        // Clear the customer's shopping cart
        shoppingCartService.clearCart(userId);

        return savedOrder;
    }
}