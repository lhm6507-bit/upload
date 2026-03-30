<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>단위 변환 결과</title>
	<link rel="preconnect" href="https://fonts.googleapis.com">
	<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
	<link href="https://fonts.googleapis.com/css2?family=Bitcount+Prop+Double+Ink:wght@100..900&display=swap" rel="stylesheet">

	<link rel="stylesheet" href="css/style.css">

</head>
<body>

<div class="result-box bg-${unit.colorC}">
	<div>변환결과</div>
	<div>${unit.num} <span class="${unit.colorC}">${unit.unit}</span></div>
	<div>↓</div>
	<div>${unit.result} <span class="${unit.colorC}">${unit.convertedUnit}</span></div>
	<div> <button onclick="history.back()">돌아가기</button> </div>
</div>

</body>
</html>