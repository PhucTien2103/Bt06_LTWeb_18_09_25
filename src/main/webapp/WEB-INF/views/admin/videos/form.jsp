<%@ page contentType="text/html; charset=UTF-8" %>
<h2>${item.id == null ? 'Tạo video' : 'Sửa video'}</h2>
<form action="${pageContext.request.contextPath}/admin/videos${item.id != null ? '/' += item.id : ''}" method="post">
  <label>Title</label><br/>
  <input name="title" value="${item.title}"/><br/>
  <label>URL</label><br/>
  <input name="url" value="${item.url}"/><br/>
  <label>Poster</label><br/>
  <input name="poster" value="${item.poster}"/><br/>
  <label>Description</label><br/>
  <textarea name="description" rows="4" cols="40">${item.description}</textarea><br/>
  <label>Views</label><br/>
  <input name="views" type="number" value="${item.views}"/><br/><br/>
  <button type="submit">Lưu</button>
</form>
