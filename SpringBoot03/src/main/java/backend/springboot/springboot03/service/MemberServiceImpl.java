package backend.springboot.springboot03.service;


import backend.springboot.springboot03.model.dto.MemberDto;
import backend.springboot.springboot03.model.repository.MemberRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MemberServiceImpl implements MemberService{

    private final MemberRepository repository;

    public MemberServiceImpl(MemberRepository repository) {
        this.repository = repository;
    }

    // 회원가입
    @Override
    public MemberDto save(MemberDto dto) {
        return repository.save(dto);
    }

    // 로그인
    @Override
    public Optional<MemberDto> findByUsername(String username, String password) {
        return repository.findByUsername(username)
                .filter(member -> member.getPassword().equals(password));   // 비밀번호를 확인하고 같다면!!
    }
}
