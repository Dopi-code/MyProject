package backend.springboot.springboot03.controller;

import backend.springboot.springboot03.model.dto.BoardDto;
import backend.springboot.springboot03.service.BoardService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/board")
public class BoardController {
    private BoardService service;

    @Autowired
    public BoardController(BoardService service) {
        this.service = service;
    }

    @GetMapping("/list")
    public String findAllByOrderByIdDesc(Model model, HttpSession session) {
        model.addAttribute("list", service.findAllByOrderByIdDesc());

        Object member = session.getAttribute("member");
        model.addAttribute("member", member);

        return "board/list";
    }

    @GetMapping("/insert")
    public String insertForm() {
        return "board/insert"; // resources/templates/board/insert.html 파일 출력해줘. (서블렛이 해줄거야)
    }

    @PostMapping("/insert")
    public String insertRes(BoardDto dto) { // @RequestParam  자동으로 해줄거야
        service.save(dto);
        return "redirect:list"; // 할거 다 했으니까, 다시 보내줘.
    }

    @GetMapping("/detail")
    // Model 은 여기 값을 View 한테 전달해줘.(택배상자)
    // id 값이 같이 넘어오고 있으므로 @RequestParam("id") 로 꺼내 써
    public String detail(@RequestParam("id") int id, Model model) {
        model.addAttribute("dto", service.findById(id));
        return "board/detail";
    }

    @GetMapping("/update")
    public String updateForm(@RequestParam("id") int id, Model model) {
        model.addAttribute("dto", service.findById(id));
        return "board/update";
    }

    @PostMapping("/update")
    public String updateRes(BoardDto dto) {
        service.saveAndFlush(dto);
        return "redirect:detail?id=" + dto.getId();
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id") int id) {
        service.deleteById(id);
        return "redirect:list";
    }
}
