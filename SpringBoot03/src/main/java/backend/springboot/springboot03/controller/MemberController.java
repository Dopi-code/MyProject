package backend.springboot.springboot03.controller;

import backend.springboot.springboot03.model.dto.MemberDto;
import backend.springboot.springboot03.service.MemberService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;


//지금 완전 기본만 하고있어.
// 추가할만한 것) 값이 비어있거나(유효성검사), 계산값 확인(서비스 값 검증)
@Controller
@RequestMapping("/member")
public class MemberController {
    private final MemberService service;

    @Autowired
    public MemberController(MemberService service) {
        this.service = service;
    }

    @GetMapping("/register")
    public String registerForm() {
        return "member/register";
    }

    @PostMapping("register")
    public String registerRes(MemberDto dto) {
        service.save(dto);
        return "redirect:login";
    }

    @GetMapping("/login")
    public String loginForm() {
        return "member/login";
    }


    @PostMapping("/login")
    public String loginRes(@RequestParam("username") String username, @RequestParam("password") String password,
                           HttpSession session, Model model) {
        /* [ session vs cookie ]
        session :
        cookie :
         */
        Optional<MemberDto> member = service.findByUsername(username, password);
        if (member.isPresent()) {
            session.setAttribute("member", member.get());
            return "redirect:/board/list";
        }
        model.addAttribute("error", "아이디 또는 비밀번호가 일치하지 않습니다!"); // 만약 값이 없어
        return "member/login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/"; // 기본 페이지로 가.
    }
}
