    <%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <!DOCTYPE html>
    <html>
    <head>
        <title>JSP - Hello World</title>

    </head>
    <body>

    <form action="bmi" method="post" enctype="multipart/form-data">
        <div>

            <div>BMI검사</div>
            <div>이름 <input name="name"> </div>
            <div>키 (CM) <input type="number" name="cm"> </div>
            <div>체중 (KG) <input type="number" name="kg"> </div>
            <div class="items">
                <div>사진</div>
                <div>
                    <input type="file" name="imgFile">
                </div>
            </div>
            <div> <button>계산</button> </div>
        </div> </form>
    </body>
    </html>