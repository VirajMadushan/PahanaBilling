<%@ page contentType="text/html;charset=UTF-8" %>
<jsp:include page="/includes/header.jsp"/>
<jsp:include page="/includes/nav.jsp"/>

<div class="container">
  <h2>Edit Item</h2>
  <form method="post" action="${pageContext.request.contextPath}/item/edit" class="form">
    <input type="hidden" name="item_id" value="${item.itemId}"/>
    <label>Name<br/><input type="text" name="item_name" value="${item.itemName}" required/></label>
    <label>Price<br/><input type="number" name="price" value="${item.price}" step="0.01" required/></label>
    <label>Quantity<br/><input type="number" name="quantity" value="${item.quantity}" min="0" required/></label>
    <button type="submit" class="btn">Update</button>
    <a class="btn" href="${pageContext.request.contextPath}/items">Cancel</a>
  </form>
</div>

<jsp:include page="/includes/footer.jsp"/>
