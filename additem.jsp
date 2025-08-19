<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="/includes/header.jsp" />

<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/dashboard.css"/>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/forms.css"/>

<main class="form-page">
  <div class="form-head">
    <h1>Add Item</h1>
  </div>

  <c:if test="${not empty error}">
    <div class="form-card" style="border-color:color-mix(in oklab, var(--danger) 40%, transparent)">
      <p style="margin:0;color:var(--text)">${error}</p>
    </div>
    <div style="height:10px"></div>
  </c:if>

  <div class="form-card">
    <form method="post" action="<c:url value='/item/add'/>" novalidate>
      <div class="form-grid">
        <div class="field grid-span-2">
          <label for="item_name">Name</label>
          <input id="item_name" name="item_name" class="input" required minlength="2" maxlength="120" autocomplete="off">
        </div>

        <div class="field">
          <label for="price">Price</label>
          <input id="price" name="price" class="input" type="number" min="0" step="0.01" value="0">
          <div class="hint">Use a decimal like 199.99</div>
        </div>

        <div class="field">
          <label for="quantity">Quantity</label>
          <input id="quantity" name="quantity" class="input" type="number" min="0" step="1" value="0">
        </div>
      </div>

      <div class="form-actions">
        <button type="submit" class="btn primary">Save</button>
        <a class="btn ghost" href="<c:url value='/items'/>">Cancel</a>
      </div>
    </form>
  </div>
</main>

<script>
  // safety guards for numbers
  const q = document.getElementById('quantity');
  const p = document.getElementById('price');
  q?.addEventListener('input', () => {
    if (q.value === '') return;
    const n = Math.max(0, parseInt(q.value || '0', 10));
    q.value = Number.isFinite(n) ? n : 0;
  });
  p?.addEventListener('input', () => {
    if (p.value === '') return;
    const x = Math.max(0, Number(p.value));
    p.value = Number.isFinite(x) ? x : 0;
  });
</script>
