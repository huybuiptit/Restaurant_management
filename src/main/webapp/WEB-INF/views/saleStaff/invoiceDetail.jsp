<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Invoice Details - Restaurant Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🧾 Invoice Details</h1>
            <p>Review invoice and process payment</p>
        </div>
        
        <div class="nav">
            <a href="${pageContext.request.contextPath}/saleStaff/home">Home</a>
            <a href="${pageContext.request.contextPath}/saleStaff/searchTable">Process Payment</a>
        </div>
        
        <div class="content">
            <c:if test="${not empty table && not empty invoice}">
                <div class="invoice-card">
                    <div class="invoice-header">
                        <div>
                            <h2 class="invoice-title">Invoice #${invoice.id}</h2>
                            <p style="color: #666; margin-top: 5px;">
                                Table: <strong>${table.description}</strong> | 
                                Seats: ${table.amountSeat} | 
                                Status: <strong>${invoice.status}</strong>
                            </p>
                        </div>
                        <div class="invoice-id">
                            <fmt:formatDate value="${invoice.createdTime}" pattern="dd/MM/yyyy HH:mm"/>
                        </div>
                    </div>
                    
                    <h3 style="color: #667eea; margin-bottom: 20px;">Order Details</h3>
                    
                    <div class="table-container">
                        <table>
                            <thead>
                                <tr>
                                    <th>Dish Name</th>
                                    <th>Quantity</th>
                                    <th>Unit Price</th>
                                    <th>Amount</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="dishOrder" items="${invoice.dishOrders}">
                                    <tr>
                                        <td><strong>${dishOrder.dish.name}</strong></td>
                                        <td>${dishOrder.quantity}</td>
                                        <td>
                                            <fmt:formatNumber value="${dishOrder.dish.price}" type="number" pattern="#,##0"/> VNĐ
                                        </td>
                                        <td>
                                            <fmt:formatNumber value="${dishOrder.estimatedAmount}" type="number" pattern="#,##0"/> VNĐ
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                    
                    <div class="invoice-total">
                        <h3>Total Amount</h3>
                        <div class="amount">
                            <fmt:formatNumber value="${invoice.totalInvoice}" type="number" pattern="#,##0"/> VNĐ
                        </div>
                    </div>
                    
                    <div style="margin-top: 30px; display: flex; gap: 15px; justify-content: center;">
                        <a href="${pageContext.request.contextPath}/saleStaff/searchTable" 
                           class="btn btn-secondary">
                            ← Back to Tables
                        </a>
                        
                        <c:if test="${invoice.status == 'Pending'}">
                            <button onclick="window.print()" class="btn btn-primary">
                                🖨️ Print Invoice
                            </button>
                            
                            <a href="${pageContext.request.contextPath}/saleStaff/paymentMethod?invoiceId=${invoice.id}&tableId=${table.id}" 
                               class="btn btn-success">
                                Proceed to Payment →
                            </a>
                        </c:if>
                        
                        <c:if test="${invoice.status == 'Paid'}">
                            <button class="btn btn-secondary" disabled>
                                Already Paid ✓
                            </button>
                        </c:if>
                    </div>
                </div>
            </c:if>
        </div>
    </div>
    
    <style media="print">
        .nav, .btn { display: none !important; }
        body { background: white; padding: 20px; }
        .container { box-shadow: none; }
        .header { background: white !important; color: #333 !important; }
    </style>
</body>
</html>

