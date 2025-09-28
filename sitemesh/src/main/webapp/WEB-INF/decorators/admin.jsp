<%@ page contentType="text/html;charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title><sitemesh:write property="title" /> - Admin</title>
</head>
<body>
	<h2>Admin Layout</h2>
	<div><%@ include file="/commons/web/header.jsp"%></div>
	<div>
		<sitemesh:write property="body" />
	</div>
	<div><%@ include file="/commons/web/footer.jsp"%></div>
</body>
</html>