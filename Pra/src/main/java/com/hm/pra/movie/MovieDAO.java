package com.hm.pra.movie;


import com.hm.pra.main.DBManager;
import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;

import javax.servlet.http.HttpServletRequest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MovieDAO {


    public static void selectAllMovie(HttpServletRequest request) {
            Connection con = null;
            PreparedStatement pstmt = null;
            ResultSet rs = null;
            String sql = "select * from movie_test";

            try {
                    con = DBManager.connect();
                    pstmt = con.prepareStatement(sql);
                    rs = pstmt.executeQuery();
                    MovieDTO dto = null;
                ArrayList<MovieDTO> movies = new ArrayList<>();

                while (rs.next()) {
                    dto = new MovieDTO();
                    dto.setNo(rs.getInt("m_no"));
                    dto.setTitle(rs.getString("m_title"));
                    dto.setActor(rs.getString("m_actor"));
                    dto.setImg(rs.getString("m_img"));
                    dto.setStory(rs.getString("m_story"));
                    movies.add(dto);
                }
                System.out.println(movies);
                request.setAttribute("movies", movies);

            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                DBManager.close(con, pstmt, rs);
            }

    }

    public static void addMovie(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement pstmt = null;
        String sql = "insert into movie_test values(movie_test_seq.nextval,?,?,?,?)";
        String path =request.getServletContext().getRealPath("movieFile");

        try {
            con = DBManager.connect();
            pstmt = con.prepareStatement(sql);

            MultipartRequest mr =new MultipartRequest(request,path,
                    1024*1024*20,"utf-8",new DefaultFileRenamePolicy());

            String title = mr.getParameter("title");
            String actor = mr.getParameter("actor");
            String fileName = mr.getFilesystemName("file");
            String story = mr.getParameter("story");
            System.out.println(title);
            System.out.println(actor);
            System.out.println(story);
            System.out.println(fileName);
            System.out.println(path);

            pstmt.setString(1, title);
            pstmt.setString(2, actor);
            pstmt.setString(3, fileName);
            pstmt.setString(4, story);

            if(pstmt.executeUpdate() == 1){
                System.out.println("add success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, pstmt, null);
        }
    }

    public static void delMovie(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement pstmt = null;
        String sql = "delete from movie_test where m_no=?";

        try {
            con = DBManager.connect();
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, request.getParameter("no"));
            if (pstmt.executeUpdate() == 1){
                System.out.println("delete success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, pstmt, null);
        }

    }

    public static void getMovie(HttpServletRequest request) {
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        String sql = "select * from movie_test where m_no=?";

        try {
            con = DBManager.connect();
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, request.getParameter("no"));
            rs = pstmt.executeQuery();
            MovieDTO dto = null;

            if (rs.next()) {
                dto = new MovieDTO();
                dto.setNo(rs.getInt("m_no"));
                dto.setTitle(rs.getString("m_title"));
                dto.setActor(rs.getString("m_actor"));
                dto.setImg(rs.getString("m_img"));
                dto.setStory(rs.getString("m_story"));
            }
            System.out.println(dto);
            request.setAttribute("movie", dto);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(con, pstmt, rs);
        }

    }
}
