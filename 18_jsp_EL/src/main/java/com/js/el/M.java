package com.js.el;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;

public class M {
    public static void calc(HttpServletRequest request) {

        String name = request.getParameter("n");
        Double mid = Double.parseDouble(request.getParameter("m"));
        Double last = Double.parseDouble(request.getParameter("f"));

        System.out.println(name);
        System.out.println(mid);
        System.out.println(last);

        Double avg = (mid + last) / 2;

        String grade = "F";
        if (avg >= 90) {
            grade = "A";
        }else if (avg >= 80) {
            grade = "B";
        }else if (avg >= 70) {
            grade = "C";
        }
        Student student = new Student();
        student.setName(name);
        student.setMid(mid);
        student.setLast(last);
        student.setGrade(grade);
        student.setAvg(avg);

        System.out.println(student);
        request.setAttribute("student", student);
    /// ////////////////////

        request.setAttribute("a","asdasd");
        request.setAttribute("b",12);

        int[] ar = {3,6,9};
        request.setAttribute("c",ar);

        Student[] ss = new Student[2];
        ss[0] =  student;
        ss[1] = new Student("s1", 90, 90, 90,"A");

        request.setAttribute("d",ss);
        /// //////////////
        ArrayList<Student> students = new ArrayList<>();
        students.add(student);
        students.add(ss[0]);
        students.add(ss[1]);
        students.add(new Student("s2", 60, 70, 65,"B"));
        request.setAttribute("students",students);

    }
}
