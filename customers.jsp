<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/includes/header.jsp" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/list.css">

<div class="page-customers-simple force-dark">

  <h1 class="page-title">Customers</h1>

  <div class="toolbar-line">
    <div class="search">
      <input type="text" placeholder="Filter by name or account no...">
    </div>
    <a href="${pageContext.request.contextPath}/customer/add" class="btn">Add Customer</a>
  </div>

  <div class="table-card">
    <table class="table">
      <thead>
      <tr>
        <th>ID</th><th>Account No</th><th>Name</th><th>Phone</th><th>Units</th><th>Actions</th>
      </tr>
      </thead>
      <tbody>
      <c:forEach var="c" items="${customers}">
        <tr>
          <td>${c.customerId}</td>
          <td>${c.accountNo}</td>
          <td>${c.name}</td>
          <td>${c.phone}</td>
          <td>${c.units}</td>
          <td>
  <a class="btn ghost sm"
     href="${pageContext.request.contextPath}/customer/edit?id=${c.customerId}">Edit</a>

  <form method="post"
        action="${pageContext.request.contextPath}/customer/delete"
        style="display:inline;">
    <input type="hidden" name="id" value="${c.customerId}"/>
    <button type="submit" class="btn danger sm"
            onclick="return confirm('Delete this customer?');">
      Delete
    </button>
  </form>
</td>

        </tr>
      </c:forEach>
      </tbody>
    </table>
  </div>
</div>
