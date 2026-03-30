<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>Title</title>
  <link rel="stylesheet" href="member.css">
  <script>
    // 삭제 버튼을 눌렀을 때 실행되는 함수
    // 매개변수 nooo : 삭제할 회원의 번호를 전달받음
    function deleteMember(nooo){

      let ok = confirm("really?"); // 팝업 확인창을 띄움, 확인 누르면 true / 취소 누르면 false 반환

      if (ok){ // 사용자가 확인을 눌렀을 때만 실행
        location.href = 'del?num='+nooo; // /del?num=3 형태의 URL로 이동
                                         // 이렇게 하면 MemberC 서블릿의 doGet()이 실행되면서
                                         // request.getParameter("num")으로 회원번호를 꺼낼 수 있음
      }
    }

    function updateMemberName(nnn,naaame){
     let name = prompt('edit?',naaame);
     location.href = 'del?num='+nnn+'&name='+name;

    }
  </script>
</head>
<body>

<div class="member-container">
  <div class="member-header">
    <div class="header-item">이름</div>
    <div class="header-item">나이</div>
  </div>

  <%-- request에 setAttribute("members", members)로 저장해둔 리스트를 반복문으로 순회 --%>
  <%-- var="m" : 반복할 때마다 꺼낸 MemberDTO 객체 하나를 m이라는 이름으로 사용 --%>
  <%-- items="${members}" : request에서 "members"라는 이름으로 꺼낸 ArrayList --%>
  <c:forEach var="m" items="${members}">
    <div class="member-row">
      <div class="member-data name"><span onclick="updateMemberName('${m.no}','${m.name}')">${m.name}</span></div> <%-- m.getName() : 현재 회원의 이름 출력 --%>
      <div class="member-data age"><span>${m.age}</span></div>   <%-- m.getAge()  : 현재 회원의 나이 출력 --%>

        <%-- 버튼 클릭 시 deleteMember() 함수 호출, 이 회원의 번호(m.no)를 인자로 넘김 --%>
      <div><button onclick="deleteMember(${m.no})">del</button></div>
    </div>
  </c:forEach> <%-- members 리스트의 모든 항목을 다 돌면 반복 종료 --%>

</div>

</body>
</html>