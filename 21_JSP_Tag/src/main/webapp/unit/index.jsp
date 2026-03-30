<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>단위 변환 입력</title>
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Bitcount+Prop+Double+Ink:wght@100..900&display=swap" rel="stylesheet">

    <link rel="stylesheet" href="css/unit.css">
</head>
<body>

<form action="unit" method="post" onsubmit="return check()">
    <div>
        <div>단위변환</div>
        <div>변환할값</div>
        <div>
            <input name="num" id="no">
        </div>
        <div>단위</div>
        <div>
            <select name="unit">
                <option value="cm">cm -> inch</option>
                <option value="㎡">㎡ -> 평</option>
                <option value="℃">℃ -> ℉</option>
                <option value="km/h">km/h -> mi/h</option>
            </select>
        </div>
        <div>
            <button>계산</button>
        </div>
    </div>
</form>

<script type="text/javascript">
    function check() {
        const numEl = document.querySelector("#no");
        if (numEl.value == "") {
            alert("필수 입력하세요!");
            numEl.focus();
            return false;
        }
        return true;
    }
</script>
</body>
</html>