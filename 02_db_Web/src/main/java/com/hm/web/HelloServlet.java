package com.hm.web;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "helloServlet", value = "/all")
public class HelloServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 전체 조회하는 일
        MemberDAO.getAllMember(request); // 멤버스라는 배열이 들어가있음

        // 어디로?
        request.getRequestDispatcher("member_list.jsp").forward(request, response);

    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        // 등록하는 일
        MemberDAO.addMember(request); // 멤버스라는 배열이 들어가있음

        // 어디로?
//        MemberDAO.getAllMember(request); // 멤버스라는 배열이 들어가있음
//
//        request.getRequestDispatcher("member_list.jsp").forward(request,response);
        response.sendRedirect("all");

    }

    public void destroy() {
    }
}