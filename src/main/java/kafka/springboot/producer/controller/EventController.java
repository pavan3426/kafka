package kafka.springboot.producer.controller;

import kafka.springboot.producer.service.KafkaMssagePulisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.stream.IntStream;


@RestController
@RequestMapping("/producer-app")
public class EventController {

    @Autowired
    private KafkaMssagePulisher kafkaMssagePulisher;

    @GetMapping("publish/{message}")
    public ResponseEntity<?> publishMessage(@PathVariable String message){
        try{
            IntStream.range(0,10000)
                            .forEach( i -> kafkaMssagePulisher.sendMessage(message +" : "+ i));

            return ResponseEntity.ok("Message published Succesfully..");
        }
        catch(Exception ex){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
