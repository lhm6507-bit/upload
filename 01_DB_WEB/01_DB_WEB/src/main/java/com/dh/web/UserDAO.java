package com.dh.web;

import javax.servlet.http.HttpServletRequest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class UserDAO {
    //데이터 엑세스 오브젝트 DAO
    public static void showAllPeople(HttpServletRequest request) {
        // 1. 값 or db  껍 3종 con, pstmt, rs(조회가 필요할때)

        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        String sql = "select * from name_age_test";
        try {
            con = DBManager.connect();
            System.out.println("connect success");
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            ArrayList<Human> humans = new ArrayList<>();
            Human human = null;
            while (rs.next()) {
                human = new Human(rs.getString("n_name"), rs.getInt("n_age"));
                humans.add(human);
            }
            System.out.println(humans);
            request.setAttribute("humans", humans);


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(rs, ps, con);
        }


    }

    public static void addPeople(HttpServletRequest request) {
            // 1. 값 or db
            Connection con = null;
            PreparedStatement ps = null;

            try {
          String name=  request.getParameter("n");
          String age =  request.getParameter("a");
            con = DBManager.connect();
            System.out.println("connect success");
            ps=con.prepareStatement("insert into name_age_test values(?,?)");
            ps.setString(1, name);
            ps.setString(2, age);

            if(ps.executeUpdate() == 1){
                System.out.println("insert success");
            }


            }catch (Exception e){
                e.printStackTrace();
            }finally {
                DBManager.close(null, ps, con);

            }

    }
}
