package backend.springboot.springboot01.controller;

import backend.springboot.springboot01.service.EmployeeService;
import org.springframework.stereotype.Controller;

@Controller
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    public int insert(String name){
        IO.println("Controller 처리 요청 받음.");
        int res = service.insertEmployee(name);
        IO.println("Controller 처리 완료");
        return res;
    }
}
