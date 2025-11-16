<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Search Payment Table - Restaurant Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🔍 Search Payment Table</h1>
            <p>Find table to process payment</p>
        </div>
        
        <div class="nav">
            <a href="${pageContext.request.contextPath}/saleStaff/home">Home</a>
            <a href="${pageContext.request.contextPath}/saleStaff/searchTable">Process Payment</a>
        </div>
        
        <div class="content">
            <div class="search-box">
                <h2>Search for Table</h2>
                <form action="${pageContext.request.contextPath}/saleStaff/searchTable" method="get" class="search-form">
                    <input type="text" 
                           name="tableName" 
                           class="search-input" 
                           placeholder="Enter table name (e.g., A1, B2, C1)..." 
                           value="${tableName}">
                    <button type="submit" class="btn btn-primary">Search</button>
                </form>
            </div>
            
            <c:if test="${not empty error}">
                <div class="alert alert-error">
                    ${error}
                </div>
            </c:if>
            
            <c:choose>
                <c:when test="${not empty tables}">
                    <h3 style="margin-bottom: 20px; color: #333;">
                        <c:choose>
                            <c:when test="${not empty tableName}">
                                Found ${tables.size()} table(s) for "${tableName}"
                            </c:when>
                            <c:otherwise>
                                All Tables (${tables.size()})
                            </c:otherwise>
                        </c:choose>
                    </h3>
                    
                    <div class="table-container">
                        <table>
                            <thead>
                                <tr>
                                    <th>Table ID</th>
                                    <th>Table Name</th>
                                    <th>Seats</th>
                                    <th>Status</th>
                                    <th>Action</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="table" items="${tables}">
                                    <tr>
                                        <td>#${table.id}</td>
                                        <td><strong>${table.description}</strong></td>
                                        <td>${table.amountSeat} seats</td>
                                        <td>
                                            <c:choose>
                                                <c:when test="${table.status == 'Available'}">
                                                    <span style="color: #38ef7d;">✓ ${table.status}</span>
                                                </c:when>
                                                <c:otherwise>
                                                    <span style="color: #667eea;">● ${table.status}</span>
                                                </c:otherwise>
                                            </c:choose>
                                        </td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/saleStaff/invoiceDetail?tableId=${table.id}" 
                                               class="btn btn-success" style="padding: 10px 20px; font-size: 0.9em;">
                                                View Invoice
                                            </a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="empty-state">
                        <h3>No tables found</h3>
                        <p>
                            <c:choose>
                                <c:when test="${not empty tableName}">
                                    Try searching with different table name
                                </c:when>
                                <c:otherwise>
                                    No tables available at the moment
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

