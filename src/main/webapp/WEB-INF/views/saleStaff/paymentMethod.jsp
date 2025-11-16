<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Select Payment Method - Restaurant Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>💳 Select Payment Method</h1>
            <p>Choose how the customer wants to pay</p>
        </div>
        
        <div class="nav">
            <a href="${pageContext.request.contextPath}/saleStaff/home">Home</a>
            <a href="${pageContext.request.contextPath}/saleStaff/searchTable">Process Payment</a>
        </div>
        
        <div class="content">
            <div class="invoice-card">
                <h2 style="color: #333; margin-bottom: 30px; text-align: center;">
                    Select Payment Method for Invoice #${invoiceId}
                </h2>
                
                <form action="${pageContext.request.contextPath}/saleStaff/confirmPayment" method="post">
                    <input type="hidden" name="invoiceId" value="${invoiceId}">
                    <input type="hidden" name="tableId" value="${tableId}">
                    
                    <div class="payment-methods">
                        <c:forEach var="method" items="${paymentMethods}">
                            <div class="payment-option">
                                <input type="radio" 
                                       id="method${method.id}" 
                                       name="paymentMethodId" 
                                       value="${method.id}" 
                                       required>
                                <label for="method${method.id}">
                                    <c:choose>
                                        <c:when test="${method.type == 'Cash'}">
                                            💵<br>
                                        </c:when>
                                        <c:when test="${method.type == 'Credit Card'}">
                                            💳<br>
                                        </c:when>
                                        <c:when test="${method.type == 'Bank Transfer'}">
                                            🏦<br>
                                        </c:when>
                                        <c:otherwise>
                                            💰<br>
                                        </c:otherwise>
                                    </c:choose>
                                    ${method.type}
                                </label>
                            </div>
                        </c:forEach>
                    </div>
                    
                    <div style="margin-top: 40px; display: flex; gap: 15px; justify-content: center;">
                        <a href="${pageContext.request.contextPath}/saleStaff/invoiceDetail?tableId=${tableId}" 
                           class="btn btn-secondary">
                            ← Back to Invoice
                        </a>
                        <button type="submit" class="btn btn-success">
                            Confirm Payment →
                        </button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</body>
</html>

