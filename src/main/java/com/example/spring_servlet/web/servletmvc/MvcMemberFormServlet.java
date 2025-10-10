package com.example.spring_servlet.web.servletmvc;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "mvcMemberFormServlet", urlPatterns = "/servlet-mvc/members/new-form")
public class MvcMemberFormServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        // 목표: controller를 통해 view를 호출
        // WEB-INF 폴더에 있으면 외부에서 URL로 직접 호출 불가 -> controller를 통과해야지만 가능
        String viewPath = "/WEB-INF/views/new-form.jsp"; // view의 경로
        RequestDispatcher dispatcher = request.getRequestDispatcher(viewPath);// controller -> view
        dispatcher.forward(request, response); // servlet에서 jsp 호출 (서버 내부에서 일어남) -> 클라이언트가 알 수 있는 redirect와 다르다.

    }
}
