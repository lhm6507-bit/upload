<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <link rel="stylesheet" href="mem.css">
    <script>
        function deleteMember(nooo) {
            let ok = confirm("really?");
            if (ok) {
                location.href = 'del?num=' + nooo;
            }
        }

        function updateMemberName(nnn,naame) {
            let name = prompt('edit?',naame)
                // alert(name);
                if (name != "" && name != null) {
                location.href = 'update?num='+nnn+'&n='+name;
                }
        }


    </script>
    <title>Title</title>
</head>
<body>


<div class="container">
    <div class="title">Member List</div>

    <c:forEach var="m" items="${members}">
        <div class="row">
        <span>   <div class="name"><span onclick="updateMemberName('${m.number}','${m.name}')">${m.name}</span></div>
            <div class="age">${m.age}</div>
            <div>
                <button onclick="deleteMember('${m.number}')">del</button>
            </div>
        </div>
    </c:forEach>
</div>

</body>
</html>
