package com.example.spring_servlet.basic.response;

import com.example.spring_servlet.basic.HelloServlet;
import com.example.spring_servlet.basic.request.HelloData;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(name = "responseJsonServlet", urlPatterns = "/response-json")
public class ResponseJsonServlet extends HelloServlet {

    private ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Content-Type: application/json
        response.setHeader("content-type", "application/json");
        response.setCharacterEncoding("utf-8");

        // java 객체 생성 setter 이용
        HelloData data = new HelloData();
        data.setUsername("kim");
        data.setAge(20);

        // java 객체 -> {"username":"kim","age":20}로 직렬화
        String result = objectMapper.writeValueAsString(data);
        response.getWriter().write(result);
    }
}
