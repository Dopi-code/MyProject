package backend.springboot.springboot03.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.List;

// board/update?id=1 처럼 글을 수정하려 할 때, "금칙어"가 있으면 수정이 안되도록 필터링.
@Slf4j
public class ContentCheckFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);    // false : session 이 없으면 만들거야? 아니.

        String uri = req.getRequestURI();
        boolean isBannedWord = findBannedWord(req.getParameter("content"));  // 조건1) 금칙어가 포함되어 있는지

        if (!"POST".equalsIgnoreCase(req.getMethod())) {    // (게시글) 입력 신호 아니면 보내
            chain.doFilter(request, response);
            return;
        }

        if (isBannedWord) {
            log.info("[알림] 금칙어가 포함되어있습니다.");
            res.sendRedirect("/board/list");  // 결론) 다시 로그인 페이지로 보내
            return;
        }
        chain.doFilter(request, response);  // 문제없으면 다음으로 보내

    }

    private boolean findBannedWord(String content) { // 금칙어 검사 로직 : 사과, 바나나, 키위
        if (content == null) return false;  // null
        List<String> bannedWords = List.of("사과", "바나나", "키위", "딸기");
        return bannedWords.stream().anyMatch(content::contains);
    }
}
