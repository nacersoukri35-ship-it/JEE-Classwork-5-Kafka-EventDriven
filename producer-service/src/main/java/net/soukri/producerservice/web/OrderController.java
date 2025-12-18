package net.soukri.producerservice.web;

import net.soukri.producerservice.model.Order;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.web.bind.annotation.*;
import java.util.Date;
import java.util.Random;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final StreamBridge streamBridge;
    private final Random random = new Random();

    public OrderController(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }

    @PostMapping("/publish")
    public String publishOrder(@RequestBody Order order) {
        order.setOrderDate(new Date());
        if (order.getId() == null) {
            order.setId(random.nextLong(1000, 9999));
        }
        streamBridge.send("orderOutput-out-0", order);
        return "Order published: " + order.getId();
    }

    @GetMapping("/publish/random")
    public String publishRandomOrder() {
        Order order = Order.builder()
                .id(random.nextLong(1000, 9999))
                .productName("Product-" + random.nextInt(100))
                .price(random.nextDouble(10, 500))
                .quantity(random.nextInt(1, 10))
                .orderDate(new Date())
                .customerId("CUST-" + random.nextInt(100))
                .build();

        streamBridge.send("orderOutput-out-0", order);
        return "Random order published: " + order;
    }
}
