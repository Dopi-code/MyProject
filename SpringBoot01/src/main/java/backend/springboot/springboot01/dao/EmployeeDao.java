package backend.springboot.springboot01.dao;

public interface EmployeeDao {
    // 이따 쓸 sql 문
    String insert_sql = "INSERT INTO employee(name, created_at) VALUES (?, ?)";

    // 메서드
    int insertEmployee(String name);
}
