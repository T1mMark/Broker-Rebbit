package uz.broker.rabbitmq.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import uz.broker.rabbitmq.config.RabbitMQConfig;
import uz.broker.rabbitmq.dto.OrderDto;

@Component
public class RMQConsumer {

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void consume(OrderDto orderDto){
        System.out.println("Consumer is able to consume message from queues " + orderDto);
    }
}
