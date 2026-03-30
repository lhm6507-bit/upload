
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="css/bmi.css">


</head>
<body>

<div class="box">


        <h1>
  BMI 결과</h1>
  <div> <img id="img" style="width: 200px" src="uploadFile/${bean.imgF}"> </div>

  <div class="info">이름 :${bean.name} </div>
  <div class="info">키 : ${bean.cm} cm</div>
  <div class="info">체중 :${bean.kg} kg</div>

  <div class="bmi">BMI : ${bean.bmi} </div>

  <div class="result">결과 : ${bean.result} </div>

  <button onclick="history.back()">다시하기</button>
</div>

</body>
</html>
