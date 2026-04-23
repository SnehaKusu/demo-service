package demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ResourceService {

    private static final Logger log = LoggerFactory.getLogger(ResourceService.class);

    private Map<String, String> resourceStatus = new HashMap<>();

    public String allocate(String resourceName) {
        log.info("Received allocation request for {}", resourceName);

        resourceStatus.put(resourceName, "PENDING");

        new Thread(() -> {
            try {
                Thread.sleep(5000);
                resourceStatus.put(resourceName, "ALLOCATED");
                log.info("Resource {} allocation completed", resourceName);
            } catch (InterruptedException e) {
                resourceStatus.put(resourceName, "FAILED");
                log.error("Allocation interrupted for {}", resourceName);
            }
        }).start();

        return "Request accepted for " + resourceName;
    }

    public String getStatus(String resourceName) {
        return resourceStatus.getOrDefault(resourceName, "NOT FOUND");
    }
}