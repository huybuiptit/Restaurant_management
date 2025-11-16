<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Restaurant Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🏪 Restaurant Management System</h1>
            <p>Welcome to our comprehensive restaurant management platform</p>
        </div>
        
        <div class="content">
            <div style="text-align: center; margin-bottom: 50px;">
                <h2 style="color: #667eea; margin-bottom: 20px;">Please select your role</h2>
                <p style="color: #666; font-size: 1.1em;">
                    Choose the appropriate portal based on your role in the restaurant
                </p>
            </div>
            
            <div class="home-cards">
                <div class="home-card">
                    <h2>👥 Customer Portal</h2>
                    <p>
                        Browse our menu, search for dishes, view detailed information, 
                        and place orders online
                    </p>
                    <a href="${pageContext.request.contextPath}/customer/login" class="btn btn-primary">
                        🔐 Customer Login →
                    </a>
                </div>
                
                <div class="home-card">
                    <h2>👨‍💼 Sale Staff Portal</h2>
                    <p>
                        Manage customer orders, process payments, handle table reservations, 
                        and manage member cards
                    </p>
                    <a href="${pageContext.request.contextPath}/staff/login" class="btn btn-success">
                        🔐 Staff Login →
                    </a>
                </div>
            </div>
            
            <div style="margin-top: 60px; padding: 30px; background: #f8f9fa; border-radius: 15px;">
                <h3 style="color: #667eea; margin-bottom: 20px; text-align: center;">
                    System Features
                </h3>
                
                <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 20px;">
                    <div>
                        <h4 style="color: #333; margin-bottom: 10px;">🔍 Module 1: Dish Search</h4>
                        <ul style="color: #666; line-height: 2;">
                            <li>Search dishes by name</li>
                            <li>View dish details</li>
                            <li>Browse full menu</li>
                        </ul>
                    </div>
                    
                    <div>
                        <h4 style="color: #333; margin-bottom: 10px;">💳 Module 3: Payment Processing</h4>
                        <ul style="color: #666; line-height: 2;">
                            <li>Search tables</li>
                            <li>View invoices</li>
                            <li>Process payments</li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>

