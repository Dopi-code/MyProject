package backend.springboot.springboot01.dao;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:employee-test;DB_CLOSE_DELAY=-1;MODE=MySQL",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect"
})
class EmployeeDaoImplIntegrationTest {

    @Autowired
    private EmployeeDao employeeDao;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void insertsEmployeeWithNullCreatedAt() {
        int rowsInserted = employeeDao.insertEmployee("Ada Lovelace");

        assertEquals(1, rowsInserted);
        Integer matchingRows = jdbcTemplate.queryForObject(
                "SELECT COUNT(*) FROM employee WHERE name = ? AND created_at IS NULL",
                Integer.class,
                "Ada Lovelace"
        );
        assertEquals(1, matchingRows);
    }
}