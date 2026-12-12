package backend.springboot.springboot03.filter;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component // Bean 으로 자동등록
public class LoginCheckFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        String uri = req.getRequestURI();
        boolean isSessionNull = session == null || session.getAttribute("member") == null;  // 조건1) 세션에 유저 정보(member)값이 없다면
        boolean isLoginPage = uri.startsWith("/member/login") || uri.startsWith("/member/register");    // 조건2) login, register 로 가지 않는 상황
        boolean isStaticResource = uri.startsWith("/css") || uri.startsWith("/js") || uri.startsWith("/images");  // 조건3) css/js 등의 파일은 로그인과 상관없이 응답해도 괜찮거든

        if (isSessionNull && !isLoginPage && !isStaticResource) {
            res.sendRedirect("/member/login");  // 결론) 다시 로그인 페이지로 보내
            return;
        }



        // 주의) 얘 적는거 절대 안까먹게 조심해!!!
        // 기능) filter 가 요청과 응답을 같이 가로채. -> 내가 만든 필터를 거쳐서
        // doFilter() = 다음 필터로 넘어가주세요~ (next() 같은 놈)
        // Filter chain 해주는 애 : request -> filter + filter + ... + dispatcher servlet [핸들러 매핑-url매핑(라우트)-@controller-@service-@repository-DB(찍고 반대로!)]  -> response
        // 비교) 메소드 체인 : 리턴이 자기 자신이라 계속 메소드 추가
        chain.doFilter(request, response);
    }
}
