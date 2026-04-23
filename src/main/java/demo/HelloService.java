package demo;

import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class HelloService {

    private static final Logger log = LoggerFactory.getLogger(HelloService.class);

    public String getMessage(String name) {
        log.info("Inside Service: generating message for {}", name);
        return "Hello " + name + " from Service Layer";
    }
}