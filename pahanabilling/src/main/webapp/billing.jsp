<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/includes/header.jsp" %>

<div class="container">
  <h1>Generate Bill</h1>

  <form method="post" action="<c:url value='/bill/generate'/>" class="card" style="max-width:560px">
    <label>Customer</label>
    <!-- IMPORTANT: we send account_no (not numeric id) -->
    <select name="account_no" required>
      <c:forEach var="cst" items="${customers}">
        <option value="${cst.accountNo}">${cst.accountNo} — ${cst.name}</option>
      </c:forEach>
    </select>

    <div class="grid-2">
      <div>
        <label>Units</label>
        <input type="number" name="units" min="1" required/>
      </div>
      <div>
        <label>Rate</label>
        <input type="number" name="unit_rate" step="0.01" min="0" required/>
      </div>
    </div>

    <button type="submit" class="button">Create &amp; Print</button>
  </form>
</div>

<%@ include file="/includes/footer.jsp" %>
