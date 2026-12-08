package backend.springboot.springboot01.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository // DAO 가 DB 에 SQL 처리를 하니까, 얘가 Repository 인거지
public class EmployeeDaoImpl implements EmployeeDao{

    // Constructor Injection
    private final JdbcTemplate jdbcTemplate;

    @Autowired // 없어도 되지만 명시.
    public EmployeeDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public int insertEmployee(String name) {
        IO.println("DaoImpl 처리 요청 받음");
        int res = jdbcTemplate.update(insert_sql, name, null);
        IO.println("DaoImpl 에서 처리 완료. res : " + res);
        return res;
    }
}
