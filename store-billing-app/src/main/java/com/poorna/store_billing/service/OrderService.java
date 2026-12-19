package com.poorna.store_billing.service;


import com.poorna.store_billing.dto.request.OrderItemRequestDTO;
import com.poorna.store_billing.dto.request.OrderRequestDTO;
import com.poorna.store_billing.dto.response.OrderResponseDTO;
import com.poorna.store_billing.model.Order;
import com.poorna.store_billing.model.Product;
import com.poorna.store_billing.repository.OrderRepository;
import com.poorna.store_billing.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final OrderRequestDTO orderRequestDTO;

    public OrderService(OrderRepository orderRepository,
                        OrderRequestDTO orderRequestDTO,
                        ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.orderRequestDTO = orderRequestDTO;
        this.productRepository = productRepository;
    }

    @Transactional
    public OrderResponseDTO addOrder(OrderRequestDTO orderRequestDTO){

        Order order = new Order();

        order.setOrderItems(
                orderRequestDTO
                        .getOrderItems()
                        .stream()
                        .map(itemDTO -> {                //changes OrderItemDTO to OrderItem
                            Product product = productRepository.findById(
                                    itemDTO.getProductId())
                                    .orElseThrow(() -> new RuntimeException("Product not found"));

                            return OrderItemRequestDTO.toOrderItem(itemDTO,order,product);
                        }).toList()

        );

        orderRepository.save(order);
        return OrderResponseDTO.toOrderResponseDTO(order);
    }


}
