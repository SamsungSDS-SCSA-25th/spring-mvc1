package com.example.spring_servlet.springmvc.v3;

import com.example.spring_servlet.domain.member.Member;
import com.example.spring_servlet.domain.member.MemberRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/springmvc/v3/members") // 공통 URI
public class SpringMemberControllerV3 {

    private MemberRepository memberRepository = MemberRepository.getInstance();

    // 꼭 V2처럼 ModelAndView를 반환하지 않아도 된다!
    @GetMapping ("/new-form")
    public String newForm() {
        return "new-form";
    }

    // 꼭 (HttpServletRequest request, HttpServletResponse response) 이렇게 안해도 된다.
    // -> @RequestParam을 이용해서 바로 매개변수를 꺼내버리자!
    @PostMapping("/save")
    public String save(
            @RequestParam("username") String username,
            @RequestParam("age") int age,
            Model model
    ) {

        // html에서 넘어 온 것 Member 객체 만들어서, Repo에 저장
        Member member = new Member(username, age);
        memberRepository.save(member);

        // model에 member 인스턴스 잠시 보관해둔다 -> view에서 사용해야 하기 때문!
        model.addAttribute("member", member);

        return "save-result";
    }

    @GetMapping("")
    public String members(Model model) {

        // Repo에서 저장된 회원들 불러와서, List 객체 만든다.
        List<Member> members = memberRepository.findAll();

        // model에 members 인스턴스 잠시 보관해둔다 -> view에서 사용해야 하기 때문!
        model.addAttribute("members", members);

        return "members";
    }

}

