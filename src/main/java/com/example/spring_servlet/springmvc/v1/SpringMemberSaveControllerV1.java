package com.example.spring_servlet.springmvc.v1;

import com.example.spring_servlet.domain.member.Member;
import com.example.spring_servlet.domain.member.MemberRepository;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.Map;

// 1. Controller 스프링 빈에 등록 - 컴포넌트 스캔의 대상
// 2. RequestMappingHandlerMapping에서 사용할 수 있음
@Controller
public class SpringMemberSaveControllerV1 {

    private MemberRepository memberRepository = MemberRepository.getInstance();

    // 아래 URL이 호출된면, 아래 메서드가 실행된다.
    @RequestMapping("/springmvc/v1/members/save")
    public ModelAndView process(HttpServletRequest request, HttpServletResponse response) {

        String username = request.getParameter("username");
        int age = Integer.parseInt(request.getParameter("age"));

        Member member = new Member(username, age);
        memberRepository.save(member);

        ModelAndView mv = new ModelAndView("save-result");
        mv.getModel().put("member", member);

        return mv;
    }

}
