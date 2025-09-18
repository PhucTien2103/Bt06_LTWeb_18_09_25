<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html><head><title>Users</title></head><body>
<h2>Users</h2>

<form method="get" action="">
  <input type="text" name="q" value="${q}" placeholder="Tìm username/fullname/email"/>
  <button type="submit">Search</button>
</form>

<p><a href="${pageContext.request.contextPath}/admin/users/new">+ Thêm mới</a></p>

<table border="1" cellpadding="6" cellspacing="0">
  <thead><tr>
    <th>ID</th><th>Username</th><th>Full name</th><th>Email</th><th>Role</th><th>Active</th><th>Action</th>
  </tr></thead>
  <tbody>
  <c:forEach var="it" items="${items}">
    <tr>
      <td>${it.id}</td>
      <td>${it.username}</td>
      <td>${it.fullName}</td>
      <td>${it.email}</td>
      <td>${it.role}</td>
      <td>${it.active}</td>
      <td>
        <a href="${pageContext.request.contextPath}/admin/users/${it.id}/edit">Sửa</a>
        <form method="post" action="${pageContext.request.contextPath}/admin/users/${it.id}/delete" style="display:inline" onsubmit="return confirm('Xoá user này?');">
          <button type="submit">Xoá</button>
        </form>
      </td>
    </tr>
  </c:forEach>
  <c:if test="${empty items}"><tr><td colspan="7">Chưa có dữ liệu</td></tr></c:if>
  </tbody>
</table>

<div style="margin-top:10px">
  Page ${page.number + 1} / ${page.totalPages} — Total: ${page.totalElements}
  <c:if test="${!page.first}">
    <a href="?q=${q}&page=${page.number - 1}&size=${page.size}">Prev</a>
  </c:if>
  <c:forEach var="i" begin="0" end="${page.totalPages - 1}">
    <a href="?q=${q}&page=${i}&size=${page.size}">${i + 1}</a>
  </c:forEach>
  <c:if test="${!page.last}">
    <a href="?q=${q}&page=${page.number + 1}&size=${page.size}">Next</a>
  </c:if>
</div>
</body></html>
