<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Category Form</title></head>
<body>
<h2>Category Form</h2>

<form method="post">
  <!-- ID readonly khi edit; khi create có thể để trống -->
  <label>ID</label><br/>
  <input type="text" name="id" value="${item.id}" readonly/><br/><br/>

  <label>Name</label><br/>
  <input type="text" name="categoryName" value="${item.categoryName}" required/><br/><br/>

  <label>Images (URL or path)</label><br/>
  <input type="text" name="images" value="${item.images}"/><br/><br/>

  <button type="submit">Lưu</button>
  <a href="${pageContext.request.contextPath}/admin/categories">Huỷ</a>
</form>

</body>
</html>
