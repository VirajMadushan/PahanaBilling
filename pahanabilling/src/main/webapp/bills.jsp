<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/includes/header.jsp" %>

<div class="table-wrap">
  <h1>Bills</h1>

  <table class="table">
    <thead>
      <tr>
        <th>Bill ID</th>
        <th>Account No</th>
        <th>Units</th>
        <th>Total</th>
        <th>Created At</th>
        <th>Actions</th>
      </tr>
    </thead>
    <tbody>
      <c:choose>
        <c:when test="${not empty bills}">
          <c:forEach var="b" items="${bills}">
            <tr>
              <td>${b.billId}</td>
              <td>${b.customerAccountNo}</td>
              <td>${b.units}</td>
              <td>${b.totalAmount}</td>
              <td>${b.createdAt}</td>
              <td><a class="link" href="<c:url value='/bill/details?id=${b.billId}'/>">Print</a></td>
            </tr>
          </c:forEach>
        </c:when>
        <c:otherwise>
          <tr><td colspan="6">No bills yet.</td></tr>
        </c:otherwise>
      </c:choose>
    </tbody>
  </table>
</div>

<%@ include file="/includes/footer.jsp" %>
