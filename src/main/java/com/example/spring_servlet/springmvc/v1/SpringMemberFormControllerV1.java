package com.example.spring_servlet.springmvc.v1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

// 1. Controller 스프링 빈에 등록 - 컴포넌트 스캔의 대상
// 2. RequestMappingHandlerMapping에서 사용할 수 있음
@Controller
public class SpringMemberFormControllerV1 {

    // 아래 URL이 호출된면, 아래 메서드가 실행된다.
    @RequestMapping("/springmvc/v1/members/new-form")
    public ModelAndView process() {
        return new ModelAndView("new-form");
    }

}
