package backend.springboot.springboot02.service;

import backend.springboot.springboot02.dto.Coffee;
import backend.springboot.springboot02.repository.CoffeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoffeeService{
    private final CoffeeRepository repository;
//    private Coffee coffee; // Entity 는 Bean 에 올려서 DI 하는게 아니구나 = 직접 관리) Entity, DTO, VO

    @Autowired
    public CoffeeService(CoffeeRepository repository) { // 생성자 주입
        this.repository = repository;
    }

    // 커피 메뉴 전체 조회
    public List<Coffee> selectAll() {
        IO.println("service 에서 커피 메뉴 전체 조회 중입니다...");
        return repository.findAll();
    }

    // 단일 메뉴 조회(이름만 반환)
    public String coffeeNameById(int id) {
        return repository.findById(id).getCoffeeName();
    }

    // 커피 단일 메뉴 주문 (id, 수량)
    public Coffee order(int id, int count) {
        IO.println("service 에서 커피 제조 중 입니다... 갈갈갈... 위이잉... ");
        Coffee coffee = repository.findById(id);

        coffee.setCount(coffee.getCount() - count); // 재고 수 - 주문 수

        return repository.save(coffee);
    }


}
