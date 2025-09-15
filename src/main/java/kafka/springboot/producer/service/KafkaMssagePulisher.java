package kafka.springboot.producer.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class KafkaMssagePulisher {

    @Autowired
    private KafkaTemplate<String,Object> template;


    public void sendMessage(String message){
        CompletableFuture<SendResult<String, Object>> future  = template.send("javaProducerSpring", message);
        future.whenComplete((result,ex) -> {
            if(ex==null){
                System.out.println("Message sent successfully: " + result.getProducerRecord().value());
            }
            else{
                System.out.println("Error sending message: " + ex.getMessage());
            }
        });
    }
}
