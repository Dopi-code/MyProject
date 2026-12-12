package backend.springboot.springboot03.filter;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class FilterConfig {

    @Bean
    public FilterRegistrationBean<ContentCheckFilter> contentCheckFilter() {
        FilterRegistrationBean<ContentCheckFilter> registrationBean = new FilterRegistrationBean<>();

        registrationBean.setFilter(new ContentCheckFilter());

        // 여기에 필터를 적용할 정확한 URL을 적어줘!
        // 만약 컨트롤러 클래스 위에 @RequestMapping("/board")가 있다면 "/board/insert"로 적어야 해.
        // registrationBean.addUrlPatterns("/board/update", "/board/insert");
        registrationBean.addUrlPatterns("/board/insert");

        // 필터가 여러 개일 때 실행 순서 (숫자가 낮을수록 먼저 실행됨)
        registrationBean.setOrder(1);

        return registrationBean;
    }
}