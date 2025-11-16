<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Search Dishes - Restaurant Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🔍 Search Dishes</h1>
            <p>Find your favorite Vietnamese dishes</p>
        </div>
        
        <div class="nav">
            <a href="${pageContext.request.contextPath}/customer/home">Home</a>
            <a href="${pageContext.request.contextPath}/searchDish">Search Dishes</a>
        </div>
        
        <div class="content">
            <div class="search-box">
                <h2>Search for Dishes</h2>
                <form action="${pageContext.request.contextPath}/searchDish" method="get" class="search-form">
                    <input type="text" 
                           name="keyword" 
                           class="search-input" 
                           placeholder="Enter dish name (e.g., Phở, Bún, Cơm)..." 
                           value="${keyword}">
                    <button type="submit" class="btn btn-primary">Search</button>
                </form>
            </div>
            
            <c:choose>
                <c:when test="${not empty dishes}">
                    <h3 style="margin-bottom: 20px; color: #333;">
                        <c:choose>
                            <c:when test="${not empty keyword}">
                                Found ${dishes.size()} dish(es) for "${keyword}"
                            </c:when>
                            <c:otherwise>
                                All Dishes (${dishes.size()})
                            </c:otherwise>
                        </c:choose>
                    </h3>
                    
                    <div class="card-grid">
                        <c:forEach var="dish" items="${dishes}">
                            <div class="card">
                                <img src="${dish.imageUrl}" alt="${dish.name}" class="card-image">
                                <div class="card-body">
                                    <h3 class="card-title">${dish.name}</h3>
                                    <p class="card-price">
                                        <fmt:formatNumber value="${dish.price}" type="number" pattern="#,##0"/> VNĐ
                                    </p>
                                    <p class="card-description">
                                        <c:choose>
                                            <c:when test="${dish.description.length() > 100}">
                                                ${dish.description.substring(0, 100)}...
                                            </c:when>
                                            <c:otherwise>
                                                ${dish.description}
                                            </c:otherwise>
                                        </c:choose>
                                    </p>
                                    <a href="${pageContext.request.contextPath}/dishDetail?id=${dish.id}" 
                                       class="btn btn-primary">
                                        View Details
                                    </a>
                                </div>
                            </div>
                        </c:forEach>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="empty-state">
                        <h3>No dishes found</h3>
                        <p>
                            <c:choose>
                                <c:when test="${not empty keyword}">
                                    Try searching with different keywords
                                </c:when>
                                <c:otherwise>
                                    No dishes available at the moment
                                </c:otherwise>
                            </c:choose>
                        </p>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</body>
</html>

