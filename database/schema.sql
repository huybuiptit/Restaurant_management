-- Restaurant Management System Database Schema
-- Drop database if exists and create new
DROP DATABASE IF EXISTS restaurant_db;
CREATE DATABASE restaurant_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE restaurant_db;

-- User Table
CREATE TABLE tblUser (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    phoneNumber VARCHAR(20),
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    createdAt TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- Customer Table
CREATE TABLE tblCustomer (
    id INT AUTO_INCREMENT PRIMARY KEY,
    userId INT,
    membershipLevel VARCHAR(50),
    FOREIGN KEY (userId) REFERENCES tblUser(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- Member Card Table
CREATE TABLE tblMemberCard (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cardNumber VARCHAR(50) UNIQUE NOT NULL,
    discount FLOAT DEFAULT 0,
    startDate DATE NOT NULL,
    expiredDate DATE NOT NULL,
    customerId INT,
    FOREIGN KEY (customerId) REFERENCES tblCustomer(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- Staff Table
CREATE TABLE tblStaff (
    id INT AUTO_INCREMENT PRIMARY KEY,
    userId INT,
    address VARCHAR(255),
    position VARCHAR(100),
    FOREIGN KEY (userId) REFERENCES tblUser(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- Sale Staff Table
CREATE TABLE tblSaleStaff (
    id INT AUTO_INCREMENT PRIMARY KEY,
    staffId INT,
    FOREIGN KEY (staffId) REFERENCES tblStaff(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- Management Staff Table
CREATE TABLE tblManagementStaff (
    id INT AUTO_INCREMENT PRIMARY KEY,
    staffId INT,
    FOREIGN KEY (staffId) REFERENCES tblStaff(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- Warehouse Staff Table
CREATE TABLE tblWarehouseStaff (
    id INT AUTO_INCREMENT PRIMARY KEY,
    staffId INT,
    FOREIGN KEY (staffId) REFERENCES tblStaff(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- Supplier Table
CREATE TABLE tblSupplier (
    id INT AUTO_INCREMENT PRIMARY KEY,
    supplierName VARCHAR(255) NOT NULL,
    phone VARCHAR(20),
    address VARCHAR(255),
    email VARCHAR(255)
) ENGINE=InnoDB;

-- Ingredient Table
CREATE TABLE tblIngredient (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    quantity VARCHAR(100),
    price FLOAT NOT NULL,
    type VARCHAR(100),
    description TEXT
) ENGINE=InnoDB;

-- Import Bill Table
CREATE TABLE tblImportBill (
    id INT AUTO_INCREMENT PRIMARY KEY,
    dateImport DATE NOT NULL,
    totalAmount FLOAT NOT NULL,
    tableId INT,
    supplierId INT,
    warehouseStaffId INT,
    FOREIGN KEY (supplierId) REFERENCES tblSupplier(id),
    FOREIGN KEY (warehouseStaffId) REFERENCES tblWarehouseStaff(id)
) ENGINE=InnoDB;

-- Supplier Stat Table
CREATE TABLE tblSupplierStat (
    id INT AUTO_INCREMENT PRIMARY KEY,
    typeStat VARCHAR(100),
    dateStat DATE NOT NULL,
    supplierId INT,
    FOREIGN KEY (supplierId) REFERENCES tblSupplier(id)
) ENGINE=InnoDB;

-- Ingredient Stat Table
CREATE TABLE tblIngredientStat (
    id INT AUTO_INCREMENT PRIMARY KEY,
    totalRevenue FLOAT,
    totalQuantity INT,
    ingredientId INT,
    FOREIGN KEY (ingredientId) REFERENCES tblIngredient(id)
) ENGINE=InnoDB;

-- Dish Table
CREATE TABLE tblDish (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    price FLOAT NOT NULL,
    description TEXT,
    imageUrl VARCHAR(500)
) ENGINE=InnoDB;

-- Combo Table
CREATE TABLE tblCombo (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    price FLOAT NOT NULL,
    description TEXT
) ENGINE=InnoDB;

-- Dish Combo (Many-to-Many relationship)
CREATE TABLE tblDishCombo (
    id INT AUTO_INCREMENT PRIMARY KEY,
    quantity FLOAT NOT NULL,
    dishId INT,
    comboId INT,
    FOREIGN KEY (dishId) REFERENCES tblDish(id) ON DELETE CASCADE,
    FOREIGN KEY (comboId) REFERENCES tblCombo(id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- Table (Restaurant Table)
CREATE TABLE tblTable (
    id INT AUTO_INCREMENT PRIMARY KEY,
    description VARCHAR(255),
    amountSeat INT NOT NULL,
    status VARCHAR(50) DEFAULT 'Available'
) ENGINE=InnoDB;

-- Table Order
CREATE TABLE tblTableOrder (
    id INT AUTO_INCREMENT PRIMARY KEY,
    dateOrder DATE NOT NULL,
    checkInTime TIME,
    checkOutTime TIME,
    status VARCHAR(50) DEFAULT 'Pending',
    tableId INT,
    customerId INT,
    FOREIGN KEY (tableId) REFERENCES tblTable(id),
    FOREIGN KEY (customerId) REFERENCES tblCustomer(id)
) ENGINE=InnoDB;

-- Invoice Table
CREATE TABLE tblInvoice (
    id INT AUTO_INCREMENT PRIMARY KEY,
    status VARCHAR(50) DEFAULT 'Pending',
    createdTime TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    totalInvoice FLOAT DEFAULT 0
) ENGINE=InnoDB;

-- Dish Order (Link between Invoice and Dish)
CREATE TABLE tblDishOrder (
    id INT AUTO_INCREMENT PRIMARY KEY,
    estimatedAmount FLOAT NOT NULL,
    quantity FLOAT NOT NULL,
    invoiceId INT,
    dishId INT,
    FOREIGN KEY (invoiceId) REFERENCES tblInvoice(id) ON DELETE CASCADE,
    FOREIGN KEY (dishId) REFERENCES tblDish(id)
) ENGINE=InnoDB;

-- Combo Order (Link between Invoice and Combo)
CREATE TABLE tblComboOrder (
    id INT AUTO_INCREMENT PRIMARY KEY,
    estimatedAmount FLOAT NOT NULL,
    quantity FLOAT NOT NULL,
    invoiceId INT,
    comboId INT,
    FOREIGN KEY (invoiceId) REFERENCES tblInvoice(id) ON DELETE CASCADE,
    FOREIGN KEY (comboId) REFERENCES tblCombo(id)
) ENGINE=InnoDB;

-- Dish Stat
CREATE TABLE tblDishStat (
    id INT AUTO_INCREMENT PRIMARY KEY,
    dateStat DATE NOT NULL,
    totalInvoiceCount FLOAT,
    dishId INT,
    FOREIGN KEY (dishId) REFERENCES tblDish(id)
) ENGINE=InnoDB;

-- Payment Method
CREATE TABLE tblPaymentMethod (
    id INT AUTO_INCREMENT PRIMARY KEY,
    type VARCHAR(100) NOT NULL,
    status VARCHAR(50) DEFAULT 'Active'
) ENGINE=InnoDB;

-- Payment Table (Link Invoice with Payment Method)
CREATE TABLE tblPayment (
    id INT AUTO_INCREMENT PRIMARY KEY,
    invoiceId INT,
    paymentMethodId INT,
    saleStaffId INT,
    tableOrderId INT,
    FOREIGN KEY (invoiceId) REFERENCES tblInvoice(id),
    FOREIGN KEY (paymentMethodId) REFERENCES tblPaymentMethod(id),
    FOREIGN KEY (saleStaffId) REFERENCES tblSaleStaff(id),
    FOREIGN KEY (tableOrderId) REFERENCES tblTableOrder(id)
) ENGINE=InnoDB;

-- Insert Sample Data

-- Users
INSERT INTO tblUser (name, email, phoneNumber, username, password) VALUES
('John Customer', 'john@customer.com', '0123456789', 'john_customer', 'password123'),
('Mary Customer', 'mary@customer.com', '0987654321', 'mary_customer', 'password123'),
('Bob Staff', 'bob@restaurant.com', '0112233445', 'bob_staff', 'password123'),
('Alice Manager', 'alice@restaurant.com', '0998877665', 'alice_manager', 'password123');

-- Customers
INSERT INTO tblCustomer (userId, membershipLevel) VALUES
(1, 'Gold'),
(2, 'Silver');

-- Staff
INSERT INTO tblStaff (userId, address, position) VALUES
(3, '123 Main St', 'Sale Staff'),
(4, '456 Admin Ave', 'Manager');

-- Sale Staff
INSERT INTO tblSaleStaff (staffId) VALUES (1);

-- Management Staff
INSERT INTO tblManagementStaff (staffId) VALUES (2);

-- Dishes
INSERT INTO tblDish (name, price, description, imageUrl) VALUES
('Phở Bò', 50000, 'Vietnamese beef noodle soup with rich broth', 'https://via.placeholder.com/300x200?text=Pho+Bo'),
('Bún Chả', 45000, 'Grilled pork with vermicelli and herbs', 'https://via.placeholder.com/300x200?text=Bun+Cha'),
('Cơm Tấm', 40000, 'Broken rice with grilled pork chop', 'https://via.placeholder.com/300x200?text=Com+Tam'),
('Bánh Mì', 25000, 'Vietnamese sandwich with various fillings', 'https://via.placeholder.com/300x200?text=Banh+Mi'),
('Gỏi Cuốn', 30000, 'Fresh spring rolls with shrimp and pork', 'https://via.placeholder.com/300x200?text=Goi+Cuon'),
('Bò Lúc Lắc', 80000, 'Shaking beef with butter and vegetables', 'https://via.placeholder.com/300x200?text=Bo+Luc+Lac'),
('Cháo Lòng', 35000, 'Porridge with pork offal', 'https://via.placeholder.com/300x200?text=Chao+Long'),
('Mì Xào', 45000, 'Stir-fried noodles with vegetables', 'https://via.placeholder.com/300x200?text=Mi+Xao'),
('Cá Kho Tộ', 70000, 'Caramelized fish in clay pot', 'https://via.placeholder.com/300x200?text=Ca+Kho+To'),
('Nem Rán', 35000, 'Fried spring rolls', 'https://via.placeholder.com/300x200?text=Nem+Ran');

-- Tables
INSERT INTO tblTable (description, amountSeat, status) VALUES
('Table A1', 4, 'Available'),
('Table A2', 4, 'Available'),
('Table A3', 6, 'Available'),
('Table B1', 2, 'Available'),
('Table B2', 2, 'Available'),
('Table C1', 8, 'Available'),
('Table C2', 8, 'Available'),
('Table D1', 10, 'Available');

-- Payment Methods
INSERT INTO tblPaymentMethod (type, status) VALUES
('Cash', 'Active'),
('Credit Card', 'Active'),
('Bank Transfer', 'Active');

-- Sample Invoice for testing
INSERT INTO tblInvoice (status, totalInvoice) VALUES
('Pending', 150000),
('Paid', 200000);

-- Sample Dish Orders
INSERT INTO tblDishOrder (estimatedAmount, quantity, invoiceId, dishId) VALUES
(50000, 1, 1, 1),
(80000, 1, 1, 6),
(25000, 1, 1, 4),
(80000, 2, 2, 6),
(40000, 1, 2, 3);

-- Sample Table Orders
INSERT INTO tblTableOrder (dateOrder, checkInTime, status, tableId, customerId) VALUES
('2024-01-15', '12:30:00', 'Active', 1, 1),
('2024-01-15', '13:00:00', 'Active', 2, 2);

-- Link Payment
INSERT INTO tblPayment (invoiceId, paymentMethodId, saleStaffId, tableOrderId) VALUES
(1, 1, 1, 1),
(2, 2, 1, 2);

