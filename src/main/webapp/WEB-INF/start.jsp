<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"  import="girlGame.Player" %>
<%
Player player = (Player)session.getAttribute("player");
 %>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>女の子選択</title>

<style type="text/css">
article{
    display: flex;
}
body{
    background-image: url("Background_img/school_in_2.png");
    background-position: 10% 10%;
    background-size: 100% auto;
}
h1{
    margin-left: 30%;
}
h3{
    margin-right: 40%;
    background-color: bisque;
    font-size: 1.5rem;
}

input{
    display: inline-block;
    height: 50px;
    width: 10rem;
}
.sid{
    width: 200px;
    height: 650px;
    text-align: center;
    overflow: hidden;
    margin-left: 100px;
}
.content{
    display: flex;
    width: 600px;
    height: 600px;
    padding-left: 10%;
    position: relative;
}
.text{
    position: absolute;
    left: 20%;
    top: 70%;
    padding-top: 1.5rem;
    font-size: 20px;
    font-weight: bold;
    z-index: 3;
}
#msg_text{
    position: absolute;
    width: 800px;
    height: auto;
    top: 0%;
    left: -20%;
    opacity: 0.5;
}
#girl{
    max-width: 800px;
    margin-left: -30%;
}
#tomo{
    position: absolute;
    width: 100px;
    left: 120%;
    bottom: 0%;
    z-index: 2;
}
</style>
</head>
<body>

<h1>アナタの好みの女の子は？</h1>
<article>
<div class="sid">
<form action="GirlServlet2" method="post">

<!--女の子選択要素１-->
<h3>ビュジュ</h3>
キレイ系<br><input type="radio" name="visual" value="0" checked><br>
元気系<br><input type="radio" name="visual" value="1"><br>
<p>//////////////////////////////////</p>
<!--女の子選択要素２-->
<h3>性格</h3>
優しい<br><input type="radio" name="personality" value="0" checked><br>
快活<br><input type="radio" name="personality" value="1"><br>
<!--決定-->
<input type="submit" value="彼女に会いに行く♡">
</form>
</div>
<div class="content">
    <img src="img/select.png" alt="">
    <img src="img/tomoda/tomoda.normal.png" alt="" id="tomo">
    <div class="text">君が転校生？<br>この学校は美少女が多いんだ！<br><%= player.getName() %>君が好きなタイプは？
    <img src="img/Msg.png" alt="" id="msg_text"></div>
</article>
</div>
</body>
</html>