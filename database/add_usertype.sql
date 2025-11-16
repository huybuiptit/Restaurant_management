-- Update database to add demo login accounts
USE restaurant_db;

-- Các tài khoản đã có trong database từ schema.sql gốc:
-- User IDs:
-- 1 - John Customer (john_customer) - CUSTOMER
-- 2 - Mary Customer (mary_customer) - CUSTOMER  
-- 3 - Bob Staff (bob_staff) - STAFF
-- 4 - Alice Manager (alice_manager) - STAFF

-- Không cần thêm gì vì đã có sẵn!
-- Chỉ cần đảm bảo passwords là 'password123' cho tất cả

-- Kiểm tra users hiện tại:
SELECT 
    u.id,
    u.name,
    u.username,
    u.password,
    CASE 
        WHEN EXISTS(SELECT 1 FROM tblCustomer c WHERE c.userId = u.id) THEN 'CUSTOMER'
        WHEN EXISTS(SELECT 1 FROM tblStaff s WHERE s.userId = u.id) THEN 'STAFF'
        ELSE 'UNKNOWN'
    END as userType
FROM tblUser u;

-- Nếu password chưa đúng, update lại:
UPDATE tblUser SET password = 'password123';

-- Confirm changes:
SELECT 
    u.username, 
    u.password,
    CASE 
        WHEN EXISTS(SELECT 1 FROM tblCustomer c WHERE c.userId = u.id) THEN 'CUSTOMER'
        WHEN EXISTS(SELECT 1 FROM tblStaff s WHERE s.userId = u.id) THEN 'STAFF'
        ELSE 'UNKNOWN'
    END as userType
FROM tblUser u;

