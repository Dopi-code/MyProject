package backend.springboot.springboot03.service;


import backend.springboot.springboot03.model.dto.BoardDto;

import java.util.List;

public interface BoardService {
    List<BoardDto> findAllByOrderByIdDesc();
    BoardDto findById(int id);
    BoardDto save(BoardDto dto);
    BoardDto saveAndFlush(BoardDto dto);
    void deleteById(int id);
}
