<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>Bill #${bill.billId}</title>
  <style>
    body{font-family:system-ui;margin:24px}
    .bill{max-width:720px;margin:auto;border:1px solid #eee;border-radius:12px;padding:24px;box-shadow:0 10px 30px rgba(0,0,0,.06)}
    .row{display:flex;justify-content:space-between;margin:8px 0}
    .muted{color:#666}
    .total{font-size:20px;font-weight:700}
    .print{margin-top:16px}
  </style>
</head>
<body>
  <div class="bill">
    <h2>PahanaBilling — Invoice #${bill.billId}</h2>
    <div class="row"><span class="muted">Date</span><span>${bill.createdAt}</span></div>
    <hr/>
    <h3>Customer</h3>
    <div>Account: ${bill.customerAccountNo}</div>
    <hr/>
    <h3>Charges</h3>
    <div class="row"><span>Units</span><span>${bill.units}</span></div>
    <div class="row total"><span>Total</span><span>${bill.totalAmount}</span></div>
    <button class="print" onclick="window.print()">Print</button>
  </div>
</body>
</html>
