<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/includes/header.jsp" />

<!-- Add the new dashboard stylesheet -->
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css"/>

<header class="topbar">
  <div class="brand">
    <span class="logo">📚</span>
    <span class="brand-name">PahanaBilling</span>
  </div>

  <nav class="topnav">
    <a class="nav-link active" href="<c:url value='/admin/dashboard'/>">Dashboard</a>
    <a class="nav-link" href="<c:url value='/customers'/>">Customers</a>
    <a class="nav-link" href="<c:url value='/items'/>">Items</a>
    <a class="nav-link" href="<c:url value='/bills'/>">Bills</a>
    <a class="nav-link" href="<c:url value='/billing'/>">Generate Bill</a>
  </nav>

  <div class="userbox">
    <div class="avatar" aria-hidden="true">
      <c:choose>
        <c:when test="${not empty sessionScope.userName}">
          
        </c:when>
        <c:otherwise>A</c:otherwise>
      </c:choose>
    </div>
    <div class="user-meta">
      <div class="name"><c:out value="${sessionScope.userName != null ? sessionScope.userName : 'Admin'}"/></div>
      <div class="email"><c:out value="${sessionScope.userEmail != null ? sessionScope.userEmail : 'admin@pahana'}"/></div>
    </div>
    <a class="btn ghost small" href="<c:url value='/logout'/>">Logout</a>
  </div>
</header>

<main class="dash">
  <section class="hero">
    <div>
      <h1>Hello, <span><c:out value="${sessionScope.userFirstName != null ? sessionScope.userFirstName : 'Admin'}"/></span></h1>
      <p class="muted">Quick actions for your daily workflow.</p>
    </div>
    <div class="actions">
      <a class="btn primary" href="<c:url value='/item/add'/>">Add New Item</a>
      <button class="btn" onclick="location.href='${pageContext.request.contextPath}/billing'">Generate Bill</button>
    </div>
  </section>

  <section class="stats grid-3">
    <a class="card link" href="<c:url value='/customers'/>">
      <div class="icon">👥</div>
      <div class="title">Manage Customers</div>
      <div class="sub">Create, edit &amp; search</div>
    </a>

    <a class="card link" href="<c:url value='/items'/>">
      <div class="icon">📦</div>
      <div class="title">Manage Items</div>
      <div class="sub">Inventory &amp; prices</div>
    </a>

    <a class="card link" href="<c:url value='/bill/generate'/>">
      <div class="icon">🧾</div>
      <div class="title">Generate Bill</div>
      <div class="sub">Print &amp; save invoices</div>
    </a>
  </section>
</main>

<footer class="foot">PahanaBilling © 2025</footer>
