<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Sale Staff Home - Restaurant Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>👨‍💼 Sale Staff Dashboard</h1>
            <p>Manage orders and process payments</p>
        </div>
        
        <div class="nav">
            <a href="${pageContext.request.contextPath}/saleStaff/home">Home</a>
            <a href="${pageContext.request.contextPath}/saleStaff/searchTable">Process Payment</a>
            <div style="float: right;">
                <span style="color: #11998e; font-weight: 600; margin-right: 15px;">
                    👤 ${sessionScope.user.name}
                </span>
                <a href="${pageContext.request.contextPath}/logout" 
                   style="background: #dc3545; color: white; padding: 8px 15px; border-radius: 5px;">
                    🚪 Đăng Xuất
                </a>
            </div>
        </div>
        
        <div class="content">
            <div class="home-cards">
                <div class="home-card">
                    <h2>💳 Process Payment</h2>
                    <p>Search for tables and process customer payments</p>
                    <a href="${pageContext.request.contextPath}/saleStaff/searchTable" class="btn btn-primary">
                        Start Processing
                    </a>
                </div>
                
                <div class="home-card">
                    <h2>📋 Take Orders</h2>
                    <p>Receive customer orders and manage table reservations</p>
                    <a href="#" class="btn btn-secondary">
                        Take Order (Coming Soon)
                    </a>
                </div>
                
                <div class="home-card">
                    <h2>👥 Customer Service</h2>
                    <p>Manage member cards and customer information</p>
                    <a href="#" class="btn btn-secondary">
                        Manage Customers (Coming Soon)
                    </a>
                </div>
            </div>
        </div>
    </div>
</body>
</html>

