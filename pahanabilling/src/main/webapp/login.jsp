<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/includes/header.jsp" %>

<div class="auth-page">
  <div class="auth-card reveal">
    <h1>Login</h1>

    <c:if test="${not empty error}">
      <div class="toast error">${error}</div>
    </c:if>

    <form class="form" method="post" action="${pageContext.request.contextPath}/login">
      <div class="form-field">
        <label>Username</label>
        <input type="text" name="username" required>
      </div>
      <div class="form-field">
        <label>Password</label>
        <input type="password" name="password" required>
      </div>
      <div class="actions">
        <button class="btn" type="submit">Login</button>
      </div>
    </form>
  </div>
</div>

<%@ include file="/includes/footer.jsp" %>
<script>
  // simple reveal
  const el=document.querySelector('.reveal');
  if(el){ new IntersectionObserver(es=>{es.forEach(e=>{if(e.isIntersecting){e.target.classList.add('in')}})}, {threshold:.08}).observe(el); }
</script>
