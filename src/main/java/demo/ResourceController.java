package demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ResourceController {

    @Autowired
    private ResourceService resourceService;

    @GetMapping("/allocate")
    public String allocate(@RequestParam String resourceName) {
        return resourceService.allocate(resourceName);
    }

    @GetMapping("/status")
    public String status(@RequestParam String resourceName) {
        return resourceService.getStatus(resourceName);
    }
}