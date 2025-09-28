<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<% request.setAttribute("title", "Danh sách Users"); %>

<h2 class="mb-3">Danh sách Users</h2>

<table class="table table-striped table-bordered align-middle">
  <thead class="table-dark">
    <tr>
      <th style="width:80px">ID</th>
      <th>Username</th>
      <th>Fullname</th>
      <th>Phone</th>
      <th style="width:120px">Image</th>
    </tr>
  </thead>
  <tbody>
    <c:forEach var="u" items="${users}">
      <tr>
        <td>${u.id}</td>
        <td>${u.username}</td>
        <td>${u.fullname}</td>
        <td>${u.phone}</td>
        <td>
          <c:if test="${not empty u.imagePath}">
            <img src="${pageContext.request.contextPath}/uploads/${u.imagePath}" alt="Avatar"
                 width="80" class="img-thumbnail"/>
          </c:if>
        </td>
      </tr>
    </c:forEach>
  </tbody>
</table>
