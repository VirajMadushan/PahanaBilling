<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<jsp:include page="/includes/header.jsp" />

<div class="container narrow">
  <h1>Edit Customer</h1>

  <form class="form-card form" method="post" action="<c:url value='/customer/edit'/>">
    <!-- Hidden key must match controller's expected name -->
    <input type="hidden" name="customer_id" value="${customer.customerId}" />

    <div class="form-grid">
      <label>Account No
        <input name="account_no" value="${customer.accountNo}" required>
      </label>

      <label>Phone
        <input name="phone" value="${customer.phone}" required>
      </label>

      <label>Name
        <input name="name" value="${customer.name}" required>
      </label>

      <label>Units
        <input type="number" name="units" value="${customer.units}" min="0" required>
      </label>

      <label class="grid-span-2">Address
        <input name="address" value="${customer.address}">
      </label>
    </div>

    <div class="form-actions">
      <button type="submit" class="btn primary">Update</button>
      <a href="<c:url value='/customers'/>" class="btn ghost">Cancel</a>
    </div>
  </form>
</div>

<jsp:include page="/includes/footer.jsp" />
