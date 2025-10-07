<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import ="girlGame.Girl"%>
    <%
    Girl girl = (Girl)session.getAttribute("girl");
    %>
<!DOCTYPE html>
<html>
<head>
<style>
    body{
        text-align: center;
	    background-image: url("Background_img/school_in_2.png");
	    background-position: 10% 10%;
	    background-size: 100% auto;
        max-height: 300px;
        overflow: hidden;
    }
    input{
            display: inline-block;
            height: 50px;
            width: 10rem;
        }
    .image-Continer{
        display: block;
        margin-left: 10%;
        margin-right: 10%;
        margin-left: 50%;
        transform: translate(-50%);
    }
    .image-Continer img{
        max-width: 250px;
    }
    .msg-text{
        display: flex;
        margin-left: 50%;
        transform: translate(-50%);
    }
    .oya{
    	height: 180px;
        position: relative;
        background-color: #FFFFFF;
    }
    .msg-text p{
        position: absolute;
        transform: translate(0%,-100px);
        margin-left: 10ch;
    }
    .Msg{
        width: 500px;
    }
    .tomo{
        width: 150px;
        height: auot;
    }
    
</style>
<link rel="stylesheet" href="">
</head>
<body>
    <div class="image-Continer">
        <img src="<%=girl.getImage(0) %>" alt="">
    </div>

    <form action="GirlServlet2" method="get">
        <input type="submit" value="決定" name="name">
    </form>
    <div class="msg-text">
        <img src="img/tomoda/tomoda.normal.png" alt="" class="tomo">
        <div class="oya">
        <img src="img/Msg.png" alt="" class="Msg">
        <p>この子なんて町じゃ一番可愛いゼ！！<br>しかも、今はフリーらしいゼ！！</p>
    </div></div>
</body>
</html>
</html>