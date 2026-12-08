package backend.springboot.springboot01.service;

import backend.springboot.springboot01.dao.EmployeeDaoImpl;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final EmployeeDaoImpl dao;

    public EmployeeService(EmployeeDaoImpl dao) {
        this.dao = dao;
    }


    public int insertEmployee(String name) {
        IO.println("Service 처리 요청 받음");
        int res = dao.insertEmployee(name);
        IO.println("Service 처리 완료");
        return res;
    }
}
