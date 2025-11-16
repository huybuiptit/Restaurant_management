<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Customer Home - Restaurant Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🍽️ Welcome to Our Restaurant</h1>
            <p>Discover delicious Vietnamese cuisine</p>
        </div>
        
        <div class="nav">
            <a href="${pageContext.request.contextPath}/customer/home">Home</a>
            <a href="${pageContext.request.contextPath}/searchDish">Search Dishes</a>
            <div style="float: right;">
                <span style="color: #667eea; font-weight: 600; margin-right: 15px;">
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
                    <h2>🔍 Search Dishes</h2>
                    <p>Browse our extensive menu and find your favorite Vietnamese dishes</p>
                    <a href="${pageContext.request.contextPath}/searchDish" class="btn btn-primary">
                        Start Searching
                    </a>
                </div>
                
                <div class="home-card">
                    <h2>📅 Book a Table</h2>
                    <p>Reserve your table in advance for a special dining experience</p>
                    <a href="#" class="btn btn-secondary">
                        Book Now (Coming Soon)
                    </a>
                </div>
                
                <div class="home-card">
                    <h2>🛒 Order Online</h2>
                    <p>Order your favorite dishes online for delivery or pickup</p>
                    <a href="#" class="btn btn-secondary">
                        Order Now (Coming Soon)
                    </a>
                </div>
            </div>
        </div>
    </div>
</body>
</html>

