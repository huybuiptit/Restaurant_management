<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>500 - Internal Server Error</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>500 - Internal Server Error</h1>
            <p>Something went wrong on our end</p>
        </div>
        
        <div class="content">
            <div class="empty-state">
                <h3>Internal Server Error</h3>
                <p>We're sorry, but something went wrong. Please try again later.</p>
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

