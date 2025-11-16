<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>404 - Page Not Found</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>404 - Page Not Found</h1>
            <p>The page you are looking for does not exist</p>
        </div>
        
        <div class="content">
            <div class="empty-state">
                <h3>Oops! Page not found</h3>
                <p>The page you requested could not be found.</p>
                <div style="margin-top: 30px;">
                    <a href="${pageContext.request.contextPath}/" class="btn btn-primary">
                        Go to Home
                    </a>
                </div>
            </div>
        </div>
    </div>
</body>
</html>

