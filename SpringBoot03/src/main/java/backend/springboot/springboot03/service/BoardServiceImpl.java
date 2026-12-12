package backend.springboot.springboot03.service;

import backend.springboot.springboot03.model.dto.BoardDto;
import backend.springboot.springboot03.model.repository.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoardServiceImpl implements BoardService {
    // 강사님이 추천하는 final 생성 후 생성자 DI 하는 방법.
    public final BoardRepository repository;

    @Autowired
    public BoardServiceImpl(BoardRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<BoardDto> findAllByOrderByIdDesc() {
        return repository.findAllByOrderByIdDesc();
    }

    @Override
    public BoardDto findById(int id) {
        return repository.findById(id).orElseThrow(()-> new RuntimeException("해당 글이 존재하지 않습니다!!"));
        // 얘만 다른 이유) findById() : Optional 리턴중
    }

    @Override
    public BoardDto save(BoardDto dto) {
        return repository.save(dto);
    }

    @Override
    public BoardDto saveAndFlush(BoardDto dto) {
        return repository.saveAndFlush(dto);
    }

    @Override
    public void deleteById(int id) {
        repository.deleteById(id);
    }
}
