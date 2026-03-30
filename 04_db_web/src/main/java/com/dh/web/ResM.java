package com.dh.web;

import com.oreilly.servlet.MultipartRequest;
import com.oreilly.servlet.multipart.DefaultFileRenamePolicy;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ResM {
    public static void showAllRes(HttpServletRequest request) {
        // DB 연결을 위한 객체들을 초기화 (finally에서 닫기 위해 바깥에 선언)
        Connection conn = null;          // DB 연결 담당
        PreparedStatement pstmt = null;  // SQL 실행 담당
        ResultSet rs = null;             // 실행 결과(데이터 테이블) 담기 담당

        try {
            // 1. DBManager를 통해 미리 설정된 DB에 접속
            conn = DBManager.connect();

            // 2. 실행할 SQL 문 작성 (restaurant_test 테이블의 모든 데이터 선택)
            String sql = "select * from restaurant_test";

            // 3. SQL 문을 실행할 준비를 함
            pstmt = conn.prepareStatement(sql);

            // 4. SQL을 실행하고 그 결과물(표 형태)을 rs 객체에 담음
            rs = pstmt.executeQuery();

            ResVO resVO = null; // 데이터를 담을 객체 변수 선언
            ArrayList<ResVO> restaurants = new ArrayList<>(); // 여러 개의 맛집 객체를 담을 리스트 생성

            // 5. 결과셋(rs)에 다음 데이터 행이 없을 때까지 반복문 실행
            while (rs.next()) {
                resVO = new ResVO(); // 한 행의 데이터를 담을 빈 객체 생성

                // DB 컬럼의 값을 가져와서 VO 객체의 필드에 각각 저장
                resVO.setNo(rs.getInt("r_no"));      // 번호 저장
                resVO.setName(rs.getString("r_name")); // 이름 저장
                resVO.setPlace(rs.getString("r_place")); // 장소 저장
                resVO.setImg(rs.getString("r_img"));   // 이미지 파일명 저장

                // 리스트에 완성된 맛집 객체를 추가
                restaurants.add(resVO);
            }

            // 6. JSP 화면에서 쓸 수 있도록 "restaurants"라는 이름으로 리스트를 바구니(request)에 담음
            request.setAttribute("restaurants", restaurants);

        } catch (Exception e) {
            // 에러 발생 시 콘솔에 에러 내용 출력
            e.printStackTrace();
        } finally {
            // 7. 사용이 끝난 DB 자원들을 반드시 닫아줌 (메모리 누수 방지)
            DBManager.close(rs, pstmt, conn);
        }
    }

    public static void addRes(HttpServletRequest req) {
        // 1. 서버 내에 파일을 실제로 저장할 경로(upload 폴더)를 동적으로 파악
        String savePath = req.getSession().getServletContext().getRealPath("upload");
        System.out.println(savePath); // 경로 확인용 콘솔 출력

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            // 2. MultipartRequest를 생성하며 동시에 파일 업로드 수행 (최대 20MB, 한글처리, 중복이름방지)
            MultipartRequest mr = new MultipartRequest(req, savePath,
                    1024 * 1024 * 20, "utf-8", new DefaultFileRenamePolicy());

            // 3. 사용자가 폼에 입력한 텍스트 값들과 업로드된 파일의 실제 이름을 가져옴
            String name = mr.getParameter("name");
            String place = mr.getParameter("place");
            String img = mr.getFilesystemName("img"); // 중복 정책이 적용된 실제 파일명

            // 4. DB에 데이터를 넣기 위한 SQL 문 작성 (시퀀스 사용, 값은 ?로 치환)
            String sql = "Insert into restaurant_test values (restaurant_test_seq.nextval ,?,?,?)";

            // 5. DB 연결 후 SQL 준비
            conn = DBManager.connect();
            pstmt = conn.prepareStatement(sql);

            // 6. SQL의 ? 자리에 실제 위에서 받은 값들을 순서대로 채워넣음
            pstmt.setString(1, name);
            pstmt.setString(2, place);
            pstmt.setString(3, img);

            // 7. SQL 실행 (영향받은 행의 개수가 1개라면 성공)
            if (pstmt.executeUpdate() == 1) {
                System.out.println("add success");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 8. DB 자원 반납 (결과셋이 없으므로 null 전달)
            DBManager.close(null, pstmt, conn);
        }
    }

    public static void delRes(HttpServletRequest request) {
        Connection conn = null;          // DB 연결 담당
        PreparedStatement pstmt = null;  // SQL 실행 담당

        try {
            conn = DBManager.connect();

            String sql = "delete restaurant_test where r_no = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, request.getParameter("no"));
            if (pstmt.executeUpdate() == 1) {
                System.out.println("delete success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(null, pstmt, conn);
        }

    }

    public static void upResName(HttpServletRequest request) {
        Connection conn = null;          // DB 연결 담당
        PreparedStatement pstmt = null;  // SQL 실행 담당
        ResultSet rs = null;             // 실행 결과(데이터 테이블) 담기 담당

        try {
            conn = DBManager.connect();
            String sql = "update restaurant_test set r_name = ? where r_no = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, request.getParameter("n"));
            pstmt.setString(2, request.getParameter("pk"));

            if (pstmt.executeUpdate() == 1) {
                System.out.println("update success");
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBManager.close(null, pstmt, conn);
        }

    }
}
