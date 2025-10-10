package com.example.spring_servlet.web.servletmvc;

import com.example.spring_servlet.domain.member.Member;
import com.example.spring_servlet.domain.member.MemberRepository;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "mvcMemberSaveServlet", urlPatterns = "/servlet-mvc/members/save")
public class MvcMemberSaveServlet extends HttpServlet {

    private MemberRepository memberRepository = MemberRepository.getInstance();

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        // request에서 Servlet으로 user 정보 꺼내서, java 객체로 만들어, memberRepo에 저장
        String username = request.getParameter("username");
        int age = Integer.parseInt(request.getParameter("age"));
        Member member = new Member(username, age);
        System.out.println("member = " + member);
        memberRepository.save(member);

        // Model에 데이터를 보관한다.
        // view는 `request.getAttribute()` 를 사용해서 데이터를 꺼내면 된다.
        request.setAttribute("member", member);

        String viewPath = "/WEB-INF/views/save-result.jsp"; // view의 경로
        RequestDispatcher dispatcher = request.getRequestDispatcher(viewPath); // controller -> view
        dispatcher.forward(request, response); // servlet에서 jsp 호출 (서버 내부에서 일어남) -> 클라이언트가 알 수 있는 redirect와 다르다.

    }
}
