# Database Setup Instructions

## Prerequisites
- MySQL Server 8.0 or higher installed
- MySQL Workbench or command line access

## Setup Steps

### 1. Configure Database Connection
Edit the file: `src/main/java/org/example/util/DBConnection.java`

Update the following constants with your MySQL configuration:
```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/restaurant_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
private static final String DB_USER = "root";
private static final String DB_PASSWORD = ""; // Your MySQL password
```

### 2. Create Database and Tables

#### Option A: Using MySQL Command Line
```bash
mysql -u root -p < database/schema.sql
```

#### Option B: Using MySQL Workbench
1. Open MySQL Workbench
2. Connect to your MySQL server
3. Open the file `database/schema.sql`
4. Execute the script (Click on the lightning bolt icon)

### 3. Verify Database Creation
```sql
USE restaurant_db;
SHOW TABLES;
```

You should see all the tables listed:
- tblUser
- tblCustomer
- tblMemberCard
- tblStaff
- tblSaleStaff
- tblManagementStaff
- tblWarehouseStaff
- tblSupplier
- tblIngredient
- tblImportBill
- tblSupplierStat
- tblIngredientStat
- tblDish
- tblCombo
- tblDishCombo
- tblTable
- tblTableOrder
- tblInvoice
- tblDishOrder
- tblComboOrder
- tblDishStat
- tblPaymentMethod
- tblPayment

### 4. Sample Data
The schema.sql file includes sample data for:
- Users (2 customers, 2 staff)
- Dishes (10 Vietnamese dishes)
- Tables (8 tables with different capacities)
- Payment Methods (Cash, Credit Card, Bank Transfer)
- Sample invoices and orders

## Database Schema Overview

### Key Entities:
- **User Management**: tblUser, tblCustomer, tblStaff
- **Menu Management**: tblDish, tblCombo, tblDishCombo
- **Order Management**: tblTable, tblTableOrder, tblInvoice
- **Payment**: tblPaymentMethod, tblPayment
- **Inventory**: tblIngredient, tblSupplier, tblImportBill
- **Statistics**: tblDishStat, tblIngredientStat, tblSupplierStat

## Troubleshooting

### Connection Issues
- Verify MySQL service is running
- Check username and password
- Ensure MySQL is listening on port 3306
- Verify firewall settings

### Character Encoding
The database uses UTF-8 (utf8mb4) for proper Vietnamese character support.

