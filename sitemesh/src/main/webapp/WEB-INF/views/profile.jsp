<%@ page contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%
request.setAttribute("title", "Profile");
%>
<div class="container my-4">
	<h2 class="mb-4">Profile</h2>
	<form:form method="post" modelAttribute="form"
		enctype="multipart/form-data">
		<div class="mb-3">
			Username:
			<form:input path="username" />
		</div>

		<div class="mb-3">
			<label>Fullname:</label>
			<form:input path="fullname" cssClass="form-control" />
		</div>
		<div class="mb-3">
			<label>Phone:</label>
			<form:input path="phone" cssClass="form-control" />
		</div>
		<div class="mb-3">
			<label>Image:</label> <input type="file" name="image"
				class="form-control" />
		</div>
		<button type="submit" class="btn btn-primary">Update</button>
	</form:form>
</div>

<!-- Hiển thị avatar nếu có -->
<c:if test="${not empty user.imagePath}">
	<div class="mb-3 text-center">
		<img
			src="${pageContext.request.contextPath}/uploads/${user.imagePath}"
			alt="Avatar" class="img-thumbnail" width="150" />
	</div>
</c:if>