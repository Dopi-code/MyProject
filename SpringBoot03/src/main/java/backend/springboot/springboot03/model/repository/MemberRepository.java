package backend.springboot.springboot03.model.repository;

import backend.springboot.springboot03.model.dto.MemberDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<MemberDto, Integer> {//MemberDto, Integer 를 통해서 JpaRepository를 받을거야
    Optional<MemberDto> findByUsername(String username);
}
