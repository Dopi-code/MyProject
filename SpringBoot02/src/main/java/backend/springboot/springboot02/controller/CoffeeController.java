package backend.springboot.springboot02.controller;

import backend.springboot.springboot02.service.CoffeeService;
import backend.springboot.springboot02.view.CoffeeConsoleView;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;

import java.util.Scanner;

@Slf4j
@Controller
public class CoffeeController {
    private final CoffeeConsoleView view;
    private final CoffeeService service;
    private final Scanner sc = new Scanner(System.in); // 콘솔에서 입력하고 사용할거라서.

    public CoffeeController(CoffeeConsoleView view, CoffeeService service) {
        this.view = view;
        this.service = service;
    }

    public void run() {
        try {
            while (true) {
                System.out.println("1. 전체 메뉴 출력 | 2. 커피 주문하기 | 3. 종료하기");
                String action = sc.nextLine();
                switch (action) {
                    case "1": // 전체 메뉴 출력
                        IO.println("저희 카페 메뉴판입니다~");
                        view.showAllList(service.selectAll());  // List<Coffee> 받아서 순서대로 잘 출력하기
                        IO.println("============================================================================================================");
                        break;
                    case "2": // 커피 메뉴 주문하기(id, count)
                        IO.println("어떤걸 주문하시겠어요?");
                        int id = Integer.parseInt(sc.nextLine());
                        String name = service.coffeeNameById(id);

                        IO.println(name + " 말이죠? 그러면 몇 잔 주문하시겠어요?");
                        int count = Integer.parseInt(sc.nextLine());
                        service.order(id, count);

                        IO.println(String.format("주문하신 %s  %d 잔 나왔습니다~",name ,count));
                        IO.println("============================================================================================================");
                        break;
                    case "3": // 종료하기
                        IO.println("안녕히가세요~");
                        return;
                    default:    // 그 외 나머지 입력
                        view.showMessage("잘못 누른거 아니야? 1, 2, 3번 중에 눌러봐                                                          요");
                        IO.println("============================================================================================================");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            log.error("error :", e);
        }

    }

}


