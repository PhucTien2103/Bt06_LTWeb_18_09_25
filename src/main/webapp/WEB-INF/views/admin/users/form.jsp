<%@ page contentType="text/html;charset=UTF-8" %>
<html><head><title>Video Form</title></head><body>
<h2>Video Form</h2>

<form method="post">
  <label>ID</label><br/>
  <input type="text" name="id" value="${item.id}" readonly/><br/><br/>

  <label>Title</label><br/>
  <input type="text" name="title" value="${item.title}" required/><br/><br/>

  <label>Description</label><br/>
  <textarea name="description" rows="4" cols="50">${item.description}</textarea><br/><br/>

  <label>URL</label><br/>
  <input type="text" name="url" value="${item.url}"/><br/><br/>

  <label>Poster</label><br/>
  <input type="text" name="poster" value="${item.poster}"/><br/><br/>

  <label>Views</label><br/>
  <input type="number" name="views" value="${item.views}"/><br/><br/>

  <label>Active</label><br/>
  <input type="checkbox" name="active" <c:if test="${item.active}">checked</c:if> /><br/><br/>

  <button type="submit">Lưu</button>
  <a href="${pageContext.request.contextPath}/admin/videos">Huỷ</a>
</form>
</body></html>
