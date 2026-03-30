package com.hm.web; // 이 클래스가 속한 패키지(폴더) 선언

// 아래는 이 클래스에서 사용할 외부 클래스들을 가져오는 import
import javax.servlet.http.HttpServletRequest; // 사용자의 HTTP 요청 정보를 담는 객체
import java.sql.Connection;                   // DB 연결을 담당하는 객체
import java.sql.PreparedStatement;            // SQL 명령을 실행하는 객체
import java.sql.ResultSet;                    // SELECT 조회 결과를 담는 객체
import java.util.ArrayList;                   // 동적 배열(리스트)을 사용하기 위한 클래스

public class MemberDAO { // DB와 관련된 작업만 전담하는 클래스 선언

    // =============================================
    // 전체 회원 조회 메서드
    // =============================================
    public static void getAllMember(HttpServletRequest request) { // 사용자 요청(request)을 매개변수로 받음

        Connection conn = null;        // DB 연결 객체, 아직 연결 전이므로 null로 초기화
        PreparedStatement pstmt = null; // SQL 실행 객체, 아직 준비 전이므로 null로 초기화
        ResultSet rs = null;           // 조회 결과 객체, 아직 결과 없으므로 null로 초기화
        String sql = "select * from member_test"; // 실행할 SQL: member_test 테이블 전체 조회

        try { // 아래 코드 실행 중 에러가 나면 catch로 이동
            conn = DBManager.connect();          // DBManager를 통해 DB에 실제 연결, 연결 객체를 conn에 저장
            pstmt = conn.prepareStatement(sql);  // 위에서 만든 SQL을 DB에 전송할 준비 (SQL 컴파일)
            rs = pstmt.executeQuery();           // SQL 실행 후 조회 결과를 rs에 저장 (SELECT에 사용)

            int no, age;         // DB에서 꺼낸 회원번호(no), 나이(age)를 임시 저장할 변수
            String name;         // DB에서 꺼낸 이름(name)을 임시 저장할 변수
            MemberDTO memberDTO = null;              // 회원 한 명의 데이터를 담을 DTO 객체 선언
            ArrayList<MemberDTO> members = new ArrayList<>(); // 전체 회원 목록을 담을 리스트 생성

            while (rs.next()) { // rs의 다음 행이 있으면 반복 (더 이상 행이 없으면 반복 종료)
                no   = rs.getInt("m_no");      // 현재 행의 m_no 컬럼 값을 int로 꺼내서 no에 저장
                name = rs.getString("m_name"); // 현재 행의 m_name 컬럼 값을 String으로 꺼내서 name에 저장
                age  = rs.getInt(3);           // 현재 행의 3번째 컬럼(m_age) 값을 int로 꺼내서 age에 저장
                memberDTO = new MemberDTO(no, name, age); // 꺼낸 값으로 MemberDTO 객체 1개 생성
                members.add(memberDTO);        // 생성한 DTO 객체를 리스트에 추가
            }

            System.out.println(members);              // 콘솔에 전체 리스트 출력 (개발 중 확인용)
            request.setAttribute("members", members); // 리스트를 "members"라는 이름으로 request에 저장
            // → 이후 JSP에서 ${members}로 꺼내 사용 가능

        } catch (Exception e) { // try 블록에서 에러 발생 시 이 블록 실행
            e.printStackTrace(); // 에러 내용을 콘솔에 출력 (어디서 에러났는지 확인용)

        } finally { // 에러 발생 여부와 관계없이 무조건 실행 (자원 반납 목적)
            DBManager.close(conn, pstmt, rs); // DB 연결, SQL객체, 결과객체를 모두 닫아서 메모리 반납
        }
    }


    // =============================================
    // 회원 추가 메서드
    // =============================================
    public static void addMember(HttpServletRequest request) { // 사용자 요청(request)을 매개변수로 받음

        Connection conn = null;        // DB 연결 객체 선언 및 null 초기화
        PreparedStatement pstmt = null; // SQL 실행 객체 선언 및 null 초기화
        // INSERT SQL: 번호는 시퀀스가 자동 생성, 이름(?)과 나이(?)는 나중에 직접 채워넣음
        String sql = "insert into member_test values (member_test_seq.nextval,?,?)";

        try {
            request.setCharacterEncoding("utf-8"); // 한글 입력값이 깨지지 않도록 인코딩 설정
            // 반드시 getParameter() 호출 전에 해야 함
            conn = DBManager.connect();            // DB에 연결
            pstmt = conn.prepareStatement(sql);    // SQL을 DB에 전송할 준비

            String name = request.getParameter("n"); // 폼에서 name="n" 으로 입력된 이름 값을 꺼냄
            String age  = request.getParameter("a"); // 폼에서 name="a" 으로 입력된 나이 값을 꺼냄

            pstmt.setString(1, name); // SQL의 첫 번째 ? 자리에 name 값을 대입
            pstmt.setString(2, age);  // SQL의 두 번째 ? 자리에 age 값을 대입

            if (pstmt.executeUpdate() == 1) { // SQL 실행 후 영향받은 행의 수가 1이면 (= 1명 추가 성공)
                System.out.println("add success"); // 콘솔에 성공 메시지 출력
            }

        } catch (Exception e) { // 에러 발생 시
            e.printStackTrace(); // 에러 내용 콘솔 출력

        } finally { // 무조건 실행
            DBManager.close(conn, pstmt, null); // DB 연결 및 SQL 객체 닫기 (조회가 없으므로 rs는 null)
        }
    }


    // =============================================
    // 회원 삭제 메서드
    // =============================================
    public static void delMember(HttpServletRequest request) { // 사용자 요청(request)을 매개변수로 받음

        Connection conn = null;        // DB 연결 객체 선언 및 null 초기화
        PreparedStatement pstmt = null; // SQL 실행 객체 선언 및 null 초기화
        String sql = "delete member_test where m_no = ?"; // 삭제할 SQL: 회원번호(?)가 일치하는 행 삭제

        try {
            conn = DBManager.connect();         // DB에 연결
            pstmt = conn.prepareStatement(sql); // SQL을 DB에 전송할 준비

            String no = request.getParameter("num"); // URL의 ?num=값 에서 회원번호를 꺼냄
            // 예: /del?num=3 이면 "3"이 꺼내짐
            pstmt.setString(1, no); // SQL의 ? 자리에 꺼낸 회원번호를 대입

            if (pstmt.executeUpdate() == 1) { // SQL 실행 후 영향받은 행의 수가 1이면 (= 1명 삭제 성공)
                System.out.println("del success"); // 콘솔에 성공 메시지 출력
            }

        } catch (Exception e) { // 에러 발생 시
            e.printStackTrace(); // 에러 내용 콘솔 출력

        } finally { // 무조건 실행
            DBManager.close(conn, pstmt, null); // DB 연결 및 SQL 객체 닫기 (조회가 없으므로 rs는 null)
        }
    }
}