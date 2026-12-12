package backend.springboot.springboot03.model.repository;

import backend.springboot.springboot03.model.dto.BoardDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BoardRepository extends JpaRepository<BoardDto, Integer> {
// JpaRepository 를 상속받았어. 기능) JPA 가 만들어놓은 method(CRUD, ...) 를 사용가능
    List<BoardDto> findAllByOrderByIdDesc();
}
