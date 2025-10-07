<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="girlGame.MakeGirl,girlGame.Player,girlGame.Girl"%>
<%
Player player = (Player)session.getAttribute("player");
Girl girl = (Girl)session.getAttribute("girl");
String talk = null;
String image = null;
String response1 = null;
String response2 = null;
if(player.getStep() == 0){
	talk = girl.getTalk(0);
	image = girl.getImage(0);
	response1 = girl.getResponse1(0);
	response2 = girl.getResponse2(0);
}else if(player.getStep() == 1){
	talk = girl.getTalk(1);
	image = girl.getImage(0);
	response1 = girl.getResponse1(1);
	response2 = girl.getResponse2(1);
}else if(player.getStep() == 2){
	talk = girl.getTalk(2);
	image = girl.getImage(0);	
	response1 = girl.getResponse1(2);
	response2 = girl.getResponse2(2);
}


%>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>girlGame</title>
<link rel="stylesheet" href="css/style.css">
<style type="text/css">
    form{
    	margin-top: 50px;
        display: inline;
    }
    body{
        text-align: center;
        background-image: url("Background_img/school_in_2.png");
        background-position: 10% 10%;
        background-size: 120% auto;
    }
    .image-Continer{
        display: block;
        margin-left: 10%;
        margin-right: 10%;
    }
    .image-Continer img{
        position: relative;
        width: 500px
        height: auto;
    }
    .msg-text{
        position: absolute;
        display: flex;
        width: 460px;
        top: 30%;
        left: 0%;
        margin-left: 50%;
        margin-right: 50%;
        transform: translate(-50%,300px);
        background-color: #FFFFFF;
        border-radius: 0.75rem;
        overflow: hidden;
    }
    .msg-text img{
        width: 450px;
        height:100px;
        margin-left: 3%;
        margin-right: 3%;
        z-index: 0;
        opacity: 0.7;
    }
    .msg-text p{
        position: absolute;
        z-index: 1;
        padding-left: 10%;
    }
    .spas{
    	height: 100px
    }
</style>
</head>
<body>
<!-- 会話バー -->
    <div class="image-Continer">
<!-- 女の子画像 -->    
        <img src="<%=image %>" alt="女の子画像 ">  
        <div class="msg-text">
    <img src="img/Msg.png" alt="">
    <p><%= talk %></p>
</div>
        </div>
    </div>

<div class="spas"></div>
<form action="GirlServlet3" method="post">
<!-- 例：デートしない？ -->  
        <input type="hidden" name="choice" value="1">
        <input type="submit" value="<%= response1%>">
</form>
<form action="GirlServlet3" method="post">
        <input type="hidden" name="choice" value="2">
        <input type="submit" value="<%= response2%>">
</form>


</body>
</html>