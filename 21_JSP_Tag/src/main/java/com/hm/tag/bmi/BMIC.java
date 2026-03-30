package com.hm.tag.bmi;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet(name = "cc", value = "/bmi")
public class BMIC extends HttpServlet {



    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        request.setAttribute("contentPage","bmi/BMI_in.jsp");
        request.getRequestDispatcher("main.jsp").forward(request,response);

    }
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        BMImodel.calc(request);

        request.setAttribute("contentPage","bmi/output.jsp");
        request.getRequestDispatcher("main.jsp").forward(request,response);

    }
    public void destroy() {
    }
}