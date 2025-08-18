<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ include file="/includes/header.jsp" %>

<div class="container">
  <div class="between">
    <h1>Items</h1>
    <a class="button" href="<c:url value='/item/add'/>">+ Add Item</a>
  </div>

  <div class="table-wrap">
    <table class="table">
      <thead>
        <tr>
          <th>ID</th>
          <th>Name</th>
          <th>Price</th>
          <th>Qty</th>
          <th>Actions</th>
        </tr>
      </thead>
      <tbody>
        <c:forEach var="it" items="${items}">
          <tr>
            <td>${it.itemId}</td>
            <td>${it.itemName}</td>
            <td>${it.price}</td>
            <td>${it.quantity}</td>
            <td>
              <a class="link" href="<c:url value='/item/edit?id=${it.itemId}'/>">Edit</a>
              |
              <form method="post" action="<c:url value='/item/delete'/>" style="display:inline"
                    onsubmit="return confirm('Delete this item?');">
                <input type="hidden" name="id" value="${it.itemId}"/>
                <button type="submit" class="link danger" style="background:none;border:none;padding:0;cursor:pointer">
                  Delete
                </button>
              </form>
            </td>
          </tr>
        </c:forEach>
        <c:if test="${empty items}">
          <tr><td colspan="5" class="muted">No items found.</td></tr>
        </c:if>
      </tbody>
    </table>
  </div>
</div>

<%@ include file="/includes/footer.jsp" %>
