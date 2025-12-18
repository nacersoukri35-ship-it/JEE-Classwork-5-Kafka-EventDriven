package net.soukri.consumerservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.function.Consumer;

@SpringBootApplication
public class ConsumerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConsumerServiceApplication.class, args);
    }

    @Bean
    public Consumer<Order> orderConsumer() {
        return order -> {
            System.out.println("*****************************");
            System.out.println("Received Order: " + order);
            System.out.println("Processing order ID: " + order.getId());
            System.out.println("Product: " + order.getProductName());
            System.out.println("Total: $" + (order.getPrice() * order.getQuantity()));
            System.out.println("*****************************");
        };
    }
}
