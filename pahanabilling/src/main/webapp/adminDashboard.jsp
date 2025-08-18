<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="/includes/header.jsp" %>

<div class="dashboard">
  <div class="sidebar">
    <div class="user">
      <div class="avatar"></div>
      <div class="name">Pahana Admin</div>
      <div class="email">admin@pahana</div>
    </div>

    <ul class="nav">
      <li class="active"><a href="<c:url value='/admin/dashboard'/>">🏠 Dashboard</a></li>
      <li><a href="<c:url value='/customers'/>">👥 Customers</a></li>
      <li><a href="<c:url value='/items'/>">🧰 Items</a></li>
      <li><a href="<c:url value='/bills'/>">🧾 Bills</a></li>
      <li><a href="<c:url value='/billing'/>">💡 Generate Bill</a></li>
      <li><a href="<c:url value='/logout'/>">🚪 Logout</a></li>
    </ul>
  </div>

  <div class="content">
    <div class="top">
      <h1>Hello, Admin</h1>
      <div class="actions">
        <button class="btn" onclick="location.href='${pageContext.request.contextPath}/item/add'">Add New Item</button>
        <button class="btn" onclick="location.href='${pageContext.request.contextPath}/billing'">Generate Bill</button>
      </div>
    </div>

    <div class="cards">
      <div class="card action" onclick="location.href='${pageContext.request.contextPath}/customers'">
        <div class="title">Manage</div>
        <div class="subtitle">Customers</div>
      </div>

      <div class="card action" onclick="location.href='${pageContext.request.contextPath}/items'">
        <div class="title">Manage</div>
        <div class="subtitle">Items</div>
      </div>

      <div class="card action" onclick="location.href='${pageContext.request.contextPath}/billing'">
        <div class="title">Generate</div>
        <div class="subtitle">Bill</div>
      </div>
    </div>

    <!-- your other dashboard widgets... -->
  </div>
</div>

<%@ include file="/includes/footer.jsp" %>
