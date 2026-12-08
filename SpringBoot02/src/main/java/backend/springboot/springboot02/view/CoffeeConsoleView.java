package backend.springboot.springboot02.view;

import backend.springboot.springboot02.dto.Coffee;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CoffeeConsoleView {
    public void showAllList(List<Coffee> coffees) {
        IO.println("showAllList 작동");
        for (Coffee c : coffees) {
            //1. Americano (수량: -5) | 2. Cafe Latte (수량: 1) | 3. Vanilla Latte (수량: 1) | 4. Cappuccino (수량: 10) | ...
            IO.print(String.format("%d. %s (수량: %d) | ", c.getId(), c.getCoffeeName(), c.getCount()));
        }
        IO.println("");
    }

    public void showMessage(String s) {
        System.out.println(" [알림] " + s);
    }
}
