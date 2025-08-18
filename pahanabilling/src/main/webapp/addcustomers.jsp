<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/includes/header.jsp" %>

<div class="form-page">
  <div class="form-card reveal">
    <h1>Add Customer</h1>

   <form class="form" method="post" action="${pageContext.request.contextPath}/customer/add">
  <div class="form-field">
    <label>Account No</label>
    <input type="text" name="account_no" required>
  </div>
  <div class="form-field">
    <label>Name</label>
    <input type="text" name="name" required>
  </div>
  <div class="form-field">
    <label>Address</label>
    <input type="text" name="address">
  </div>
  <div class="form-field">
    <label>Phone</label>
    <input type="text" name="phone">
  </div>
  <div class="form-field">
    <label>Units</label>
    <input type="number" name="units" value="0" min="0">
  </div>
  <div class="actions">
    <button class="btn" type="submit">Save</button>
    <a class="btn ghost" href="${pageContext.request.contextPath}/admin/dashboard">Cancel</a>
  </div>
</form>

  </div>
</div>

<%@ include file="/includes/footer.jsp" %>
<script>
  const r=document.querySelector('.reveal');
  if(r){ new IntersectionObserver(es=>{es.forEach(e=>{if(e.isIntersecting){r.classList.add('in')}})},{threshold:.08}).observe(r); }
</script>
