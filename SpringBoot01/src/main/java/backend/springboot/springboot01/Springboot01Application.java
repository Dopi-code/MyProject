package backend.springboot.springboot01;

import backend.springboot.springboot01.controller.EmployeeController;
import backend.springboot.springboot01.dao.EmployeeDaoImpl;
import backend.springboot.springboot01.service.EmployeeService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootApplication
public class Springboot01Application {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(Springboot01Application.class, args);

        EmployeeController controller = context.getBean(EmployeeController.class);

        int result = controller.insert("박도영");
        IO.println("최종 결과 : " + result);
    }

}
