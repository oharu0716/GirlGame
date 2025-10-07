<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"
    import="girlGame.MakeGirl,girlGame.Player,girlGame.Girl" %>
<%
Player player = (Player)session.getAttribute("player");
Girl girl = (Girl)session.getAttribute("girl");
String talk = null;
String image = null;
if(player.getStep() == 0){
	talk = girl.getTalk(3);
	image = girl.getImage(1);
}else if(player.getStep() == 1){
	talk = girl.getTalk(4);
	image = girl.getImage(2);
}else if(player.getStep() == 2){
	if(player.getChoice() == 2){
		talk = girl.getTalk(4);
		image = girl.getImage(2);
	}else{
	talk = girl.getTalk(5);
	image = girl.getImage(3);
	}
}
%>     
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="css/style.css">
</head>
<body>

<!-- 会話バー -->
<div class="image-Continer">
   
    <!-- 女の子画像 -->    
            <img src="<%= image %>" alt="">
    <!-- 会話内容 -->        
            <div class="text"></div>
        </div>
    
    <form action="GirlServlet3" method="post">
   <div class="talk"> 
   <p><%=talk %>
    <!-- 例：わーい！これからよろしくね -->
    </p></div>
</form>
</body>
</html>