<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%@ include file="/includes/header.jsp" %>

<div class="container">
  <h1>Add Item</h1>

  <c:if test="${not empty error}">
    <div class="toast error">${error}</div>
  </c:if>

  <form method="post" action="<c:url value='/item/add'/>" class="form-card form">
  <label>Name <input name="item_name" required></label>
  <label>Price <input type="number" step="0.01" name="price" required></label>
  <label>Quantity <input type="number" min="0" name="quantity" required></label>

  <div class="actions">
    <button type="submit" class="btn primary">Save</button>
    <a href="<c:url value='/items'/>" class="btn ghost">Cancel</a>
  </div>
</form>

</div>

<%@ include file="/includes/footer.jsp" %>
