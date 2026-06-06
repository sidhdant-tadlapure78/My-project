
package com.example.demo.rest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {

	
    private static final Logger logger = LoggerFactory.getLogger(MessageController.class);

    @GetMapping("/welcome")
    public String welComeMsg() {
        logger.info("Welcome API called started");
        String msg = "sidhdant";
        logger.info("Response: " + msg);
        logger.info("Welcome API called ended");

        return msg;
    }

    @GetMapping("/grit")
    public String gritMsg() {
        logger.info("Grit API called started");
        String msg = "good Morning";
        logger.info("Response: " + msg);
        logger.info("grit API called ended");

        
        return msg;
    }
}