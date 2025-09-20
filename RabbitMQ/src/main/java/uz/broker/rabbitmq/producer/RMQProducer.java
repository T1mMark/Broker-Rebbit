package uz.broker.rabbitmq.producer;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import uz.broker.rabbitmq.config.RabbitMQConfig;
import uz.broker.rabbitmq.dto.OrderDto;
import uz.broker.rabbitmq.entity.Order;

@RestController
@RequestMapping("/api")
public class RMQProducer {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @PostMapping("/order")
    public OrderDto placeOrder(@RequestBody Order order) {
        OrderDto orderDto = new OrderDto(order,"Order Placed","Hi Producer your order is Placed");
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE, RabbitMQConfig.ROUTING_KEY, orderDto);
        return orderDto;
    }

}
