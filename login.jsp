<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<link rel="stylesheet" href="<c:url value='/assets/css/auth.css'/>?v=2"/>

<div class="auth-layout">
  <div class="auth-card">
    <div class="brand"><span class="logo">📚</span><span class="name">PahanaBilling</span></div>
    <h1 class="auth-title">Sign in</h1>

    <c:if test="${not empty error}">
      <div class="alert">⚠️ <span>${error}</span></div>
    </c:if>

    <form class="auth-form" method="post" action="<c:url value='/login'/>">
      <label class="field">
        <span class="label">Email / Username</span>
        <div class="input-wrap">
          <input class="input" type="text" name="username" placeholder="you@company.com" autocomplete="username" required />
        </div>
      </label>

      <label class="field">
        <span class="label">Password</span>
        <div class="input-wrap">
          <input id="pwd" class="input" type="password" name="password" placeholder="••••••••" autocomplete="current-password" required />
          <button type="button" class="show-toggle" onclick="pwd.type=pwd.type==='password'?'text':'password'">show</button>
        </div>
      </label>

      <div class="row">
        <label class="chk"><input type="checkbox" name="remember" /> Remember me</label>
        <a class="link" href="<c:url value='/forgot'/>">Forgot password?</a>
      </div>

      <button class="btn primary full" type="submit">Sign in</button>
    </form>

    <p class="muted">PahanaBilling © 2025</p>
  </div>
</div>
