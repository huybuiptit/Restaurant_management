<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Payment Confirmed - Restaurant Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>✅ Payment Confirmed</h1>
            <p>Transaction completed successfully</p>
        </div>
        
        <div class="nav">
            <a href="${pageContext.request.contextPath}/saleStaff/home">Home</a>
            <a href="${pageContext.request.contextPath}/saleStaff/searchTable">Process Payment</a>
        </div>
        
        <div class="content">
            <div class="success-message">
                <h2>✓ Payment Successful!</h2>
                <p style="margin-top: 20px;">
                    Invoice <strong>#${invoiceId}</strong> has been paid successfully
                </p>
                <p style="margin-top: 10px;">
                    Payment Method: <strong>${paymentMethod}</strong>
                </p>
            </div>
            
            <div style="text-align: center; margin-top: 40px;">
                <p style="color: #666; margin-bottom: 20px; font-size: 1.1em;">
                    You can now print the receipt and deliver it to the customer
                </p>
                
                <div style="display: flex; gap: 15px; justify-content: center; flex-wrap: wrap;">
                    <button onclick="window.print()" class="btn btn-primary">
                        🖨️ Print Receipt
                    </button>
                    <a href="${pageContext.request.contextPath}/saleStaff/searchTable" class="btn btn-success">
                        Process Another Payment
                    </a>
                    <a href="${pageContext.request.contextPath}/saleStaff/home" class="btn btn-secondary">
                        Back to Dashboard
                    </a>
                </div>
            </div>
            
            <div class="invoice-card" style="margin-top: 40px;">
                <h3 style="color: #667eea; margin-bottom: 20px;">Transaction Details</h3>
                <table style="width: 100%; border: none;">
                    <tr>
                        <td style="border: none; padding: 10px; color: #666;">Invoice ID:</td>
                        <td style="border: none; padding: 10px;"><strong>#${invoiceId}</strong></td>
                    </tr>
                    <tr>
                        <td style="border: none; padding: 10px; color: #666;">Payment Method:</td>
                        <td style="border: none; padding: 10px;"><strong>${paymentMethod}</strong></td>
                    </tr>
                    <tr>
                        <td style="border: none; padding: 10px; color: #666;">Status:</td>
                        <td style="border: none; padding: 10px;">
                            <strong style="color: #38ef7d;">✓ Paid</strong>
                        </td>
                    </tr>
                    <tr>
                        <td style="border: none; padding: 10px; color: #666;">Date/Time:</td>
                        <td style="border: none; padding: 10px;">
                            <strong><%= new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new java.util.Date()) %></strong>
                        </td>
                    </tr>
                </table>
            </div>
        </div>
    </div>
    
    <style media="print">
        .nav, .btn { display: none; }
        body { background: white; }
        .container { box-shadow: none; }
    </style>
</body>
</html>

