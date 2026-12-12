package backend.springboot.springboot03.service;


import backend.springboot.springboot03.model.dto.MemberDto;

import java.util.Optional;

public interface MemberService {
    MemberDto save(MemberDto dto);
    Optional<MemberDto> findByUsername(String username, String password);

}
