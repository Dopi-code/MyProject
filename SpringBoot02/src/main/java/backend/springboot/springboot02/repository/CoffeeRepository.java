package backend.springboot.springboot02.repository;

import backend.springboot.springboot02.dto.Coffee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
                                     // 메서드명 기반 쿼리<관리하는 객체, PK 타입>
public interface CoffeeRepository extends JpaRepository<Coffee, Integer> {
    Coffee findById(int id); // 재고 확인

}
