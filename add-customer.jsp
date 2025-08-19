<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/includes/header.jsp" />

<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css"/>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/forms.css"/>

<main class="form-page">
  <div class="form-head">
    <h1>Add Customer</h1>
  </div>

  <c:if test="${not empty error}">
    <div class="form-card" style="border-color:color-mix(in oklab, var(--danger) 40%, transparent)">
      <p style="margin:0;color:var(--text)">${error}</p>
    </div>
    <div style="height:10px"></div>
  </c:if>

  <div class="form-card">
    <form class="form" method="post" action="<c:url value='/customer/add'/>" novalidate>
      <div class="form-grid">
        <div class="field">
          <label for="account_no">Account No</label>
          <input id="account_no" name="account_no" class="input" inputmode="numeric" pattern="[0-9]{1,20}" 
                 title="Digits only" required autocomplete="off">
          <div class="hint">Digits only</div>
        </div>

        <div class="field">
          <label for="name">Name</label>
          <input id="name" name="name" class="input" required minlength="2" maxlength="80" autocomplete="name">
        </div>

        <div class="field">
          <label for="phone">Phone</label>
          <input id="phone" name="phone" class="input" inputmode="tel" maxlength="20" placeholder="+94 7X XXX XXXX">
        </div>

        <div class="field">
          <label for="units">Units</label>
          <input id="units" name="units" class="input" type="number" min="0" step="1" value="0" required>
        </div>

        <div class="field grid-span-2">
          <label for="address">Address</label>
          <input id="address" name="address" class="input" maxlength="160" autocomplete="street-address">
        </div>
      </div>

      <div class="form-actions">
        <button type="submit" class="btn primary">Save</button>
        <a class="btn ghost" href="<c:url value='/customers'/>">Cancel</a>
      </div>
    </form>
  </div>
</main>

<script>
  // Light client-side sanitizers to keep inputs clean
  const numOnly = (el) => el && el.addEventListener('input', () => {
    el.value = el.value.replace(/\D+/g,'');
  });
  numOnly(document.getElementById('account_no'));

  const units = document.getElementById('units');
  if (units) units.addEventListener('input', () => {
    if (units.value === '') return;
    const n = Math.max(0, parseInt(units.value || '0', 10));
    units.value = Number.isFinite(n) ? n : 0;
  });
</script>
