package backend.springboot.springboot02;

import backend.springboot.springboot02.controller.CoffeeController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBoot02Application {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(SpringBoot02Application.class, args);

        CoffeeController controller = context.getBean(CoffeeController.class);

        controller.run();
    }

}
