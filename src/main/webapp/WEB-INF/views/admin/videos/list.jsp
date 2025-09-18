<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<h2>Videos</h2>

<form method="get" action="">
  <input type="text" name="q" value="${q}" placeholder="Tìm tiêu đề..."/>
  <button type="submit">Search</button>
</form>

<p><a href="${pageContext.request.contextPath}/admin/videos/new">+ Thêm mới</a></p>

<table border="1" cellspacing="0" cellpadding="6">
  <tr><th>ID</th><th>Title</th><th>Views</th><th>Action</th></tr>
  <c:forEach var="v" items="${items}">
    <tr>
      <td>${v.id}</td>
      <td>${v.title}</td>
      <td>${v.views}</td>
      <td>
        <a href="${pageContext.request.contextPath}/admin/videos/${v.id}/edit">Sửa</a>
        <form action="${pageContext.request.contextPath}/admin/videos/${v.id}/delete" method="post" style="display:inline">
          <button type="submit">Xoá</button>
        </form>
      </td>
    </tr>
  </c:forEach>
</table>

<p>
  Page ${page.number + 1} / ${page.totalPages} — Total: ${page.totalElements}
</p>
