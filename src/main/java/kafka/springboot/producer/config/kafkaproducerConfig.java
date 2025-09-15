package kafka.springboot.producer.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class kafkaproducerConfig {

    @Bean
    public NewTopic topicCreation(){
        return new NewTopic("javaProducerSpring", 5, (short) 1);
    }
}
