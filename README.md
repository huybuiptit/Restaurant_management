# Restaurant Management System

A comprehensive Java EE web application for restaurant management, built with Servlet, JSP, MySQL, and following MVC architecture pattern.

## 📋 Project Overview

This system provides functionality for restaurant management with different modules for customers and staff:

### Implemented Modules:

**Module 1: Customer Searches for Dish Information**
- Search dishes by name/keyword
- View complete dish list
- View detailed dish information with images, prices, and descriptions

**Module 3: Sale Staff Receives Payment**
- Search tables by name
- View table invoices
- Review ordered dishes with quantities and prices
- Select payment method (Cash, Credit Card, Bank Transfer)
- Confirm and process payments
- Print receipts

## 🛠️ Technology Stack

- **Backend:** Java EE, Servlets 4.0
- **Frontend:** JSP, JSTL, HTML5, CSS3
- **Database:** MySQL 8.0
- **Server:** Apache Tomcat 9.0+
- **Build Tool:** Maven
- **Architecture:** MVC (Model-View-Controller)

## 📁 Project Structure

```
restaurant-management/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/example/
│   │   │       ├── controller/      # Servlets (Controllers)
│   │   │       │   ├── CustomerHomeServlet.java
│   │   │       │   ├── SearchDishServlet.java
│   │   │       │   ├── DishDetailServlet.java
│   │   │       │   ├── SaleStaffHomeServlet.java
│   │   │       │   ├── SearchPaymentTableServlet.java
│   │   │       │   ├── InvoiceDetailServlet.java
│   │   │       │   ├── PaymentMethodServlet.java
│   │   │       │   └── ConfirmPaymentServlet.java
│   │   │       ├── dao/              # Data Access Objects
│   │   │       │   ├── DishDAO.java
│   │   │       │   ├── InvoiceDAO.java
│   │   │       │   ├── PaymentMethodDAO.java
│   │   │       │   └── TableDAO.java
│   │   │       ├── model/            # Entity Models
│   │   │       │   ├── Dish.java
│   │   │       │   ├── Invoice.java
│   │   │       │   ├── DishOrder.java
│   │   │       │   ├── Table.java
│   │   │       │   ├── TableOrder.java
│   │   │       │   ├── PaymentMethod.java
│   │   │       │   └── Payment.java
│   │   │       ├── util/             # Utility Classes
│   │   │       │   └── DBConnection.java
│   │   │       └── filter/           # Filters
│   │   │           └── CharacterEncodingFilter.java
│   │   ├── resources/
│   │   └── webapp/
│   │       ├── WEB-INF/
│   │       │   ├── views/
│   │       │   │   ├── customer/     # Customer Views
│   │       │   │   │   ├── home.jsp
│   │       │   │   │   ├── searchDish.jsp
│   │       │   │   │   └── dishDetail.jsp
│   │       │   │   ├── saleStaff/    # Sale Staff Views
│   │       │   │   │   ├── home.jsp
│   │       │   │   │   ├── searchPaymentTable.jsp
│   │       │   │   │   ├── invoiceDetail.jsp
│   │       │   │   │   ├── paymentMethod.jsp
│   │       │   │   │   └── confirmPayment.jsp
│   │       │   │   └── error/        # Error Pages
│   │       │   │       ├── 404.jsp
│   │       │   │       └── 500.jsp
│   │       │   └── web.xml           # Web Configuration
│   │       ├── css/
│   │       │   └── style.css         # Modern UI Styles
│   │       └── index.jsp             # Landing Page
├── database/
│   ├── schema.sql                    # Database Schema & Sample Data
│   └── README.md                     # Database Setup Guide
├── pom.xml                           # Maven Configuration
└── README.md                         # This file
```

## 🚀 Setup Instructions

### Prerequisites

1. **Java Development Kit (JDK) 11 or higher**
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Verify installation: `java -version`

2. **Apache Maven 3.6+**
   - Download from: https://maven.apache.org/download.cgi
   - Verify installation: `mvn -version`

3. **Apache Tomcat 9.0+**
   - Download from: https://tomcat.apache.org/download-90.cgi
   - Extract to a directory (e.g., `C:\tomcat` or `/usr/local/tomcat`)

4. **MySQL 8.0+**
   - Download from: https://dev.mysql.com/downloads/mysql/
   - Or use XAMPP/WAMP/MAMP

5. **IDE (Optional but Recommended)**
   - IntelliJ IDEA, Eclipse, or NetBeans

### Database Setup

1. **Start MySQL Server**
   ```bash
   # Windows (if using XAMPP)
   Start XAMPP Control Panel and start MySQL
   
   # Linux/Mac
   sudo systemctl start mysql
   # or
   mysql.server start
   ```

2. **Configure Database Connection**
   
   Edit `src/main/java/org/example/util/DBConnection.java`:
   ```java
   private static final String DB_URL = "jdbc:mysql://localhost:3306/restaurant_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
   private static final String DB_USER = "root";
   private static final String DB_PASSWORD = ""; // Your MySQL password
   ```

3. **Create Database and Tables**
   
   **Option A: Using MySQL Command Line**
   ```bash
   mysql -u root -p < database/schema.sql
   ```
   
   **Option B: Using MySQL Workbench**
   - Open MySQL Workbench
   - Connect to your MySQL server
   - File → Open SQL Script → Select `database/schema.sql`
   - Execute (⚡ lightning bolt icon)

4. **Verify Database**
   ```sql
   USE restaurant_db;
   SHOW TABLES;
   SELECT * FROM tblDish;
   ```

### Application Setup

1. **Clone/Download the Project**
   ```bash
   cd D:\demo
   # Project files should be here
   ```

2. **Build the Project**
   ```bash
   mvn clean install
   ```
   
   This will:
   - Download all dependencies
   - Compile Java files
   - Create WAR file in `target/restaurant-management.war`

3. **Deploy to Tomcat**

   **Option A: Manual Deployment**
   - Copy `target/restaurant-management.war` to Tomcat's `webapps` directory
   - Start Tomcat
   - Tomcat will auto-extract the WAR file

   **Option B: IDE Deployment (IntelliJ IDEA)**
   - Run → Edit Configurations
   - Add New Configuration → Tomcat Server → Local
   - Configure Tomcat installation directory
   - Add `restaurant-management:war exploded` to deployment
   - Click Run

   **Option C: IDE Deployment (Eclipse)**
   - Right-click project → Run As → Run on Server
   - Select Tomcat server
   - Finish

4. **Start Tomcat**
   
   **Windows:**
   ```bash
   cd C:\tomcat\bin
   startup.bat
   ```
   
   **Linux/Mac:**
   ```bash
   cd /usr/local/tomcat/bin
   ./startup.sh
   ```

5. **Access the Application**
   
   Open your browser and navigate to:
   ```
   http://localhost:8080/restaurant-management/
   ```

## 📱 Application Usage

### For Customers (Module 1)

1. **Access Customer Portal**
   - Click "Enter Customer Portal" on the home page
   - Or navigate to: `http://localhost:8080/restaurant-management/customer/home`

2. **Search for Dishes**
   - Click "Start Searching" or "Search Dishes"
   - Enter keyword (e.g., "Phở", "Bún", "Cơm")
   - Click "Search" button
   - Browse all dishes or search results

3. **View Dish Details**
   - Click "View Details" on any dish card
   - See full description, price, and image
   - Click "Back to Search" to return

### For Sale Staff (Module 3)

1. **Access Sale Staff Portal**
   - Click "Enter Sale Staff Portal" on the home page
   - Or navigate to: `http://localhost:8080/restaurant-management/saleStaff/home`

2. **Process Payment**
   - Click "Start Processing" or "Process Payment"
   - Search for table by name (e.g., "A1", "B2")
   - Or view all tables

3. **View Invoice**
   - Click "View Invoice" for the selected table
   - Review ordered dishes, quantities, and prices
   - Check total amount

4. **Select Payment Method**
   - Click "Proceed to Payment"
   - Choose payment method:
     - 💵 Cash
     - 💳 Credit Card
     - 🏦 Bank Transfer
   - Click "Confirm Payment"

5. **Complete Transaction**
   - View payment confirmation
   - Print receipt (optional)
   - Process another payment or return to dashboard

## 🎨 Features

### Implemented Features

✅ **Customer Module:**
- Beautiful landing page with role selection
- Dish search with keyword filtering
- Display all dishes in responsive card grid
- Detailed dish view with images and descriptions
- Modern, gradient-based UI design

✅ **Sale Staff Module:**
- Staff dashboard
- Table search functionality
- Invoice viewing with order details
- Payment method selection with radio buttons
- Payment confirmation page
- Receipt printing support

✅ **Technical Features:**
- MVC architecture pattern
- Database connection pooling
- UTF-8 character encoding support
- Error handling (404, 500 pages)
- Responsive design for mobile devices
- Print-friendly receipt layout

### Planned Features (Coming Soon)

🔄 **Future Enhancements:**
- User authentication and authorization
- Table booking/reservation system
- Online ordering with shopping cart
- Member card management
- Management staff statistics dashboard
- Warehouse staff inventory management
- Supplier management
- Combo menu creation
- Real-time table status updates

## 🗄️ Database Schema

The application uses the following main tables:

- `tblUser` - User accounts
- `tblCustomer` - Customer information
- `tblStaff` - Staff information
- `tblDish` - Menu dishes
- `tblTable` - Restaurant tables
- `tblInvoice` - Customer invoices
- `tblDishOrder` - Invoice line items
- `tblPaymentMethod` - Payment methods
- `tblPayment` - Payment records

See `database/schema.sql` for complete schema and sample data.

## 🧪 Testing

### Test Data

The database includes sample data:
- **10 Vietnamese dishes** (Phở Bò, Bún Chả, Cơm Tấm, etc.)
- **8 tables** with different capacities
- **3 payment methods** (Cash, Credit Card, Bank Transfer)
- **2 sample invoices** with orders

### Manual Testing

1. **Test Customer Dish Search:**
   - Search for "Phở" → Should return "Phở Bò"
   - Search for "Bún" → Should return "Bún Chả"
   - Empty search → Should show all 10 dishes
   - Click dish → Should show detailed view

2. **Test Sale Staff Payment:**
   - Search for "A1" → Should find Table A1
   - Click "View Invoice" → Should display invoice #1 or #2
   - Select payment method → Should highlight selected option
   - Confirm payment → Should show success message
   - Invoice status should update to "Paid"

## 🐛 Troubleshooting

### Common Issues

**Problem: Cannot connect to database**
- **Solution:** 
  - Verify MySQL is running
  - Check database credentials in `DBConnection.java`
  - Ensure database `restaurant_db` exists
  - Test with: `mysql -u root -p` and `USE restaurant_db;`

**Problem: 404 Error on all pages**
- **Solution:**
  - Check WAR file deployed to Tomcat webapps
  - Verify context path is `/restaurant-management`
  - Clear Tomcat work directory
  - Restart Tomcat

**Problem: JSP not displaying Vietnamese characters**
- **Solution:**
  - Ensure all JSP files have `<%@ page contentType="text/html;charset=UTF-8" %>`
  - Verify database uses `utf8mb4` encoding
  - Check `CharacterEncodingFilter` is active

**Problem: CSS not loading**
- **Solution:**
  - Check `style.css` exists in `src/main/webapp/css/`
  - Verify MIME type mapping in `web.xml`
  - Clear browser cache (Ctrl+F5)
  - Check browser console for 404 errors

**Problem: Tomcat port 8080 already in use**
- **Solution:**
  - Change port in Tomcat's `server.xml`
  - Or stop other application using port 8080

## 📄 License

This project is created for educational purposes as part of a restaurant management system course.

## 👥 Contributors

- Project developed based on UML diagrams and requirements
- Follows MVC architecture and Java EE best practices

## 📞 Support

For issues or questions:
1. Check the troubleshooting section
2. Review database setup in `database/README.md`
3. Verify Tomcat logs in `logs/catalina.out`

## 🎯 Project Goals Achieved

✅ MVC Architecture implementation
✅ MySQL database integration
✅ Servlet-based controllers
✅ JSP-based views with JSTL
✅ DAO pattern for data access
✅ Modern, responsive UI design
✅ Two complete modules implemented
✅ Following UML diagrams and sequence flows
✅ UTF-8 Vietnamese character support
✅ Production-ready deployment structure

---

**Version:** 1.0.0  
**Last Updated:** November 2024  
**Java Version:** 11+  
**Tomcat Version:** 9.0+  
**MySQL Version:** 8.0+

