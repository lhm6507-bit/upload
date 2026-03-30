package com.hm.tag.unit;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "unit", value = "/unit")
public class HelloServlet extends HttpServlet {



    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
                // 일을 시켜야한다
        request.setAttribute("contentPage","unit/index.jsp");

                // 어디로?
        request.getRequestDispatcher("main.jsp").forward(request,response);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        UnitModel.calc(request);

        request.setAttribute("contentPage","unit/output.jsp");
        request.getRequestDispatcher("main.jsp").forward(request,response);
    }

    public void destroy() {
    }
}