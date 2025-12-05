package ie.atu.greatingservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreatingController {
    @GetMapping("/health")
    public String hello(){
        return "ok";
    }

    @GetMapping("/api/greet/{name}")
    public String greet(@PathVariable String name){
        return "Hello, " + name + " from Service A!";
    }
}
