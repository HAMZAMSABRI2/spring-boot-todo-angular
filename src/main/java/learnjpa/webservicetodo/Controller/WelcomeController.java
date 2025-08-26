package learnjpa.webservicetodo.Controller;



import learnjpa.webservicetodo.Controller.Response.HelloWorldResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin
public class WelcomeController {



    public String message = "Welcome to Spring Boot!";
    
    @GetMapping("hello-world")
    public HelloWorldResponse helloWorldWelcome() {
        return new HelloWorldResponse(message);
    }

    @GetMapping("hello-world/{name}")
    public HelloWorldResponse helloWorld(@PathVariable("name") String name) {
        return new HelloWorldResponse(String.format("Hello, %s! M/Miss ee" , name));
    }
}
