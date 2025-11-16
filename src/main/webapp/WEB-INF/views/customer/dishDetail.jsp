<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${dish.name} - Restaurant Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🍽️ Dish Details</h1>
            <p>Detailed information about your selected dish</p>
        </div>
        
        <div class="nav">
            <a href="${pageContext.request.contextPath}/customer/home">Home</a>
            <a href="${pageContext.request.contextPath}/searchDish">Search Dishes</a>
        </div>
        
        <div class="content">
            <c:if test="${not empty dish}">
                <div class="detail-container">
                    <div>
                        <img src="${dish.imageUrl}" alt="${dish.name}" class="detail-image">
                    </div>
                    
                    <div class="detail-info">
                        <h1>${dish.name}</h1>
                        
                        <div class="price">
                            <fmt:formatNumber value="${dish.price}" type="number" pattern="#,##0"/> VNĐ
                        </div>
                        
                        <div class="description">
                            <h3 style="margin-bottom: 15px; color: #667eea;">Description</h3>
                            <p>${dish.description}</p>
                        </div>
                        
                        <div style="display: flex; gap: 15px; flex-wrap: wrap;">
                            <a href="${pageContext.request.contextPath}/searchDish" class="btn btn-secondary">
                                ← Back to Search
                            </a>
                            <a href="#" class="btn btn-success">
                                Add to Cart (Coming Soon)
                            </a>
                        </div>
                    </div>
                </div>
            </c:if>
        </div>
    </div>
</body>
</html>

