# 🧪 Testing Guide - Restaurant Management System

## Quick Test Scenarios

### ✅ Scenario 1: Customer Searches for Vietnamese Dishes (Module 1)

#### Step-by-Step Testing

**1. Access Customer Portal**
```
URL: http://localhost:8080/restaurant-management/
Action: Click "Enter Customer Portal →"
```

**2. Navigate to Search Page**
```
Expected: Customer home page with "Start Searching" button
Action: Click "Start Searching"
```

**3. Test: View All Dishes (No Search)**
```
Action: Leave search box empty, click "Search"
Expected Result: 
- Display "All Dishes (10)" heading
- Show 10 Vietnamese dishes in card grid:
  * Phở Bò (50,000 VNĐ)
  * Bún Chả (45,000 VNĐ)
  * Cơm Tấm (40,000 VNĐ)
  * Bánh Mì (25,000 VNĐ)
  * Gỏi Cuốn (30,000 VNĐ)
  * Bò Lúc Lắc (80,000 VNĐ)
  * Cháo Lòng (35,000 VNĐ)
  * Mì Xào (45,000 VNĐ)
  * Cá Kho Tộ (70,000 VNĐ)
  * Nem Rán (35,000 VNĐ)
- Each card shows: image, name, price, description, "View Details" button
```

**4. Test: Search for "Phở"**
```
Action: Enter "Phở" in search box, click "Search"
Expected Result:
- Display "Found 1 dish(es) for 'Phở'"
- Show only "Phở Bò" card
- Price: 50,000 VNĐ
- Description visible
```

**5. Test: Search for "Bún"**
```
Action: Enter "Bún" in search box, click "Search"
Expected Result:
- Display "Found 1 dish(es) for 'Bún'"
- Show only "Bún Chả" card
- Price: 45,000 VNĐ
```

**6. Test: View Dish Details**
```
Action: Click "View Details" on any dish (e.g., "Phở Bò")
Expected Result:
- Navigate to dish detail page
- Show large dish image on left
- Show dish information on right:
  * Name: Phở Bò
  * Price: 50,000 VNĐ (large, colored)
  * Full description
  * "← Back to Search" button
  * "Add to Cart (Coming Soon)" button
```

**7. Test: Back Navigation**
```
Action: Click "← Back to Search"
Expected Result:
- Return to search page
- Previous search keyword still in search box
- Search results still displayed
```

**8. Test: Empty Search**
```
Action: Search for "xyz123" (non-existent)
Expected Result:
- Display "No dishes found"
- Message: "Try searching with different keywords"
- No dish cards displayed
```

---

### ✅ Scenario 2: Sale Staff Processes Payment (Module 3)

#### Step-by-Step Testing

**1. Access Sale Staff Portal**
```
URL: http://localhost:8080/restaurant-management/
Action: Click "Enter Sale Staff Portal →"
```

**2. Navigate to Payment Processing**
```
Expected: Sale Staff home page with dashboard
Action: Click "Start Processing"
```

**3. Test: View All Tables**
```
Action: Leave search box empty, click "Search"
Expected Result:
- Display "All Tables (8)" heading
- Show table list with columns:
  * Table ID (e.g., #1, #2)
  * Table Name (e.g., Table A1, Table A2)
  * Seats (e.g., 4 seats, 6 seats)
  * Status (Available/Occupied)
  * "View Invoice" button
- 8 tables total displayed
```

**4. Test: Search for Table "A1"**
```
Action: Enter "A1" in search box, click "Search"
Expected Result:
- Display "Found 1 table(s) for 'A1'"
- Show only "Table A1"
- Table details: 4 seats, status visible
- "View Invoice" button available
```

**5. Test: View Invoice for Table**
```
Action: Click "View Invoice" on Table A1 (or any table with ID ≤ 4)
Expected Result:
- Display invoice details page
- Header shows:
  * Invoice #1 or #2
  * Table name and seats
  * Invoice status: "Pending"
  * Created date/time
- Order details table shows:
  * Column: Dish Name, Quantity, Unit Price, Amount
  * Multiple dishes listed
  * Example row: Phở Bò | 1 | 50,000 VNĐ | 50,000 VNĐ
- Total amount highlighted in colored box
- Buttons: "← Back to Tables" and "Proceed to Payment →"
```

**6. Test: Proceed to Payment Method Selection**
```
Action: Click "Proceed to Payment →"
Expected Result:
- Navigate to payment method selection page
- Header: "Select Payment Method for Invoice #X"
- Display 3 payment options in grid:
  1. 💵 Cash
  2. 💳 Credit Card
  3. 🏦 Bank Transfer
- Radio buttons for selection
- Buttons: "← Back to Invoice" and "Confirm Payment →"
```

**7. Test: Select Payment Method**
```
Action: Click on "💵 Cash" option
Expected Result:
- Cash option card highlights
- Changes color (gradient purple/blue)
- Transforms with animation
- Radio button selected
```

**8. Test: Confirm Payment**
```
Action: Click "Confirm Payment →"
Expected Result:
- Navigate to confirmation page
- Large success message: "✓ Payment Successful!"
- Display:
  * Invoice number
  * Payment method used: "Cash"
  * Transaction date/time
  * "Paid" status with green checkmark
- Buttons available:
  * "🖨️ Print Receipt"
  * "Process Another Payment"
  * "Back to Dashboard"
```

**9. Test: Print Receipt**
```
Action: Click "🖨️ Print Receipt"
Expected Result:
- Browser print dialog opens
- Print preview shows:
  * Transaction details
  * No navigation buttons in print view
  * Clean, professional receipt layout
```

**10. Test: Verify Payment Status**
```
Action: Navigate back to table search, find same table again
Expected Result:
- Invoice status should now show "Paid" (if viewing same invoice)
- "Proceed to Payment" button disabled or shows "Already Paid ✓"
```

**11. Test: Process Another Payment**
```
Action: Click "Process Another Payment"
Expected Result:
- Navigate back to table search page
- Can start new payment process
```

---

## 🎯 Feature Checklist

### Module 1: Customer Dish Search

| Feature | Status | Test Result |
|---------|--------|-------------|
| View all dishes | ☐ | |
| Search by keyword | ☐ | |
| Display dish cards | ☐ | |
| Show dish images | ☐ | |
| Format prices correctly | ☐ | |
| View dish details | ☐ | |
| Back navigation | ☐ | |
| Empty state handling | ☐ | |
| Responsive design | ☐ | |
| Vietnamese characters | ☐ | |

### Module 3: Sale Staff Payment

| Feature | Status | Test Result |
|---------|--------|-------------|
| View all tables | ☐ | |
| Search tables by name | ☐ | |
| Display table information | ☐ | |
| View invoice details | ☐ | |
| Show ordered dishes | ☐ | |
| Calculate total amount | ☐ | |
| Select payment method | ☐ | |
| Confirm payment | ☐ | |
| Update invoice status | ☐ | |
| Print receipt | ☐ | |

---

## 🐛 Common Test Issues & Solutions

### Issue 1: Dishes Not Displaying
**Symptoms:** Search page loads but no dishes shown

**Check:**
1. Database connection working?
   ```sql
   mysql -u root -p
   USE restaurant_db;
   SELECT COUNT(*) FROM tblDish;
   -- Should return 10
   ```

2. Check Tomcat logs:
   ```
   <TOMCAT_HOME>/logs/catalina.out
   Look for: SQLException or connection errors
   ```

**Solution:**
- Verify MySQL is running
- Check database password in `DBConnection.java`
- Ensure sample data loaded from `schema.sql`

### Issue 2: Vietnamese Characters Show as "???"
**Symptoms:** Dish names display incorrectly

**Check:**
1. Browser encoding: Should be UTF-8
2. Database encoding:
   ```sql
   SHOW CREATE DATABASE restaurant_db;
   -- Should show: CHARACTER SET utf8mb4
   ```

**Solution:**
- Reload page with Ctrl+F5 (clear cache)
- Verify JSP has UTF-8 charset
- Re-run `schema.sql` if database encoding wrong

### Issue 3: Payment Not Processing
**Symptoms:** Click "Confirm Payment" but status doesn't change

**Check:**
1. Invoice exists in database:
   ```sql
   SELECT * FROM tblInvoice WHERE id = 1;
   ```

2. Check servlet logs for errors

**Solution:**
- Verify invoice ID is valid
- Check InvoiceDAO.updateInvoiceStatus() method
- Ensure database connection is active

### Issue 4: CSS Not Loading
**Symptoms:** Pages display without styling

**Check:**
1. File exists: `src/main/webapp/css/style.css`
2. Browser console (F12) for 404 errors
3. Correct path in JSP:
   ```jsp
   <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
   ```

**Solution:**
- Clear browser cache (Ctrl+F5)
- Check Tomcat logs for CSS request
- Verify MIME type in web.xml

### Issue 5: 404 on All Pages
**Symptoms:** Every page shows 404 error

**Check:**
1. WAR deployed:
   ```
   <TOMCAT_HOME>/webapps/restaurant-management/
   -- Folder should exist
   ```

2. Context path correct:
   ```
   http://localhost:8080/restaurant-management/
   -- Not: http://localhost:8080/demo/
   ```

**Solution:**
- Redeploy WAR file
- Delete `<TOMCAT_HOME>/work/` folder
- Restart Tomcat

---

## 📊 Test Data Reference

### Sample Dishes (10 total)

| ID | Name | Price | Description |
|----|------|-------|-------------|
| 1 | Phở Bò | 50,000 | Vietnamese beef noodle soup |
| 2 | Bún Chả | 45,000 | Grilled pork with vermicelli |
| 3 | Cơm Tấm | 40,000 | Broken rice with pork chop |
| 4 | Bánh Mì | 25,000 | Vietnamese sandwich |
| 5 | Gỏi Cuốn | 30,000 | Fresh spring rolls |
| 6 | Bò Lúc Lắc | 80,000 | Shaking beef |
| 7 | Cháo Lòng | 35,000 | Porridge with pork offal |
| 8 | Mì Xào | 45,000 | Stir-fried noodles |
| 9 | Cá Kho Tộ | 70,000 | Caramelized fish |
| 10 | Nem Rán | 35,000 | Fried spring rolls |

### Sample Tables (8 total)

| ID | Name | Seats | Status |
|----|------|-------|--------|
| 1 | Table A1 | 4 | Available |
| 2 | Table A2 | 4 | Available |
| 3 | Table A3 | 6 | Available |
| 4 | Table B1 | 2 | Available |
| 5 | Table B2 | 2 | Available |
| 6 | Table C1 | 8 | Available |
| 7 | Table C2 | 8 | Available |
| 8 | Table D1 | 10 | Available |

### Sample Invoices (2 total)

**Invoice #1** (Total: 150,000 VNĐ)
- Phở Bò × 1 = 50,000 VNĐ
- Bò Lúc Lắc × 1 = 80,000 VNĐ
- Bánh Mì × 1 = 25,000 VNĐ

**Invoice #2** (Total: 200,000 VNĐ)
- Bò Lúc Lắc × 2 = 160,000 VNĐ
- Cơm Tấm × 1 = 40,000 VNĐ

### Payment Methods (3 total)

1. Cash (ID: 1)
2. Credit Card (ID: 2)
3. Bank Transfer (ID: 3)

---

## 🔍 Advanced Testing

### Test Responsive Design

1. **Desktop View (> 1200px)**
   - Open browser at full screen
   - Dishes should display in 3-4 columns grid
   - All features visible

2. **Tablet View (768px - 1200px)**
   - Resize browser or use DevTools (F12)
   - Dishes should display in 2 columns
   - Layout adjusts smoothly

3. **Mobile View (< 768px)**
   - Resize to phone width
   - Dishes should display in single column
   - Search form stacks vertically
   - All features still accessible

### Test Edge Cases

1. **Very Long Dish Name**
   ```sql
   INSERT INTO tblDish (name, price, description, imageUrl) 
   VALUES ('Món Ăn Có Tên Rất Rất Rất Dài Test', 100000, 'Test', 'https://via.placeholder.com/300');
   ```
   - Should display without breaking layout

2. **Special Characters in Search**
   - Search: "Phở@#$%"
   - Should handle gracefully without errors

3. **SQL Injection Attempt**
   - Search: "' OR '1'='1"
   - Should not return all dishes (protected by PreparedStatement)

4. **Multiple Payment Attempts**
   - Try to pay same invoice twice
   - Second attempt should show "Already Paid"

---

## ✅ Test Completion Checklist

### Pre-Testing Setup
- [ ] MySQL server running
- [ ] Database `restaurant_db` created
- [ ] Sample data loaded
- [ ] Tomcat server started
- [ ] Application deployed
- [ ] Can access home page

### Module 1 Tests
- [ ] Customer home page loads
- [ ] Search page displays all dishes
- [ ] Keyword search works correctly
- [ ] Dish details page displays correctly
- [ ] Back navigation works
- [ ] Empty search handled properly
- [ ] Images load correctly
- [ ] Prices formatted correctly
- [ ] Vietnamese text displays correctly

### Module 3 Tests
- [ ] Sale staff home page loads
- [ ] Table search displays all tables
- [ ] Table keyword search works
- [ ] Invoice details display correctly
- [ ] Order items show in table
- [ ] Total amount calculated correctly
- [ ] Payment method selection works
- [ ] Radio button selection visual feedback
- [ ] Payment confirmation works
- [ ] Invoice status updates
- [ ] Print receipt function works
- [ ] Navigation between pages works

### Cross-Browser Testing
- [ ] Chrome/Edge (Chromium)
- [ ] Firefox
- [ ] Safari (if on Mac)

### Responsive Testing
- [ ] Desktop view (> 1200px)
- [ ] Tablet view (768px - 1200px)
- [ ] Mobile view (< 768px)

---

## 📝 Test Report Template

```
TEST DATE: __________
TESTER: __________
ENVIRONMENT:
- OS: __________
- Browser: __________
- Java Version: __________
- Tomcat Version: __________
- MySQL Version: __________

MODULE 1 RESULTS:
□ PASS  □ FAIL  - View all dishes
□ PASS  □ FAIL  - Search dishes
□ PASS  □ FAIL  - View details
□ PASS  □ FAIL  - Navigation
Notes: __________

MODULE 3 RESULTS:
□ PASS  □ FAIL  - View tables
□ PASS  □ FAIL  - View invoice
□ PASS  □ FAIL  - Select payment
□ PASS  □ FAIL  - Confirm payment
Notes: __________

ISSUES FOUND:
1. __________
2. __________

OVERALL STATUS: □ PASS  □ FAIL  □ PASS WITH ISSUES
```

---

## 🎓 Learning Points from Testing

During testing, observe:

1. **MVC Flow:** How request flows from JSP → Servlet → DAO → Database
2. **Error Handling:** How application handles invalid inputs
3. **Data Validation:** PreparedStatement prevents SQL injection
4. **Session Management:** How data persists across requests
5. **Responsive Design:** How CSS media queries work
6. **Database Relationships:** Foreign keys maintaining data integrity

---

**Happy Testing! 🧪✨**

Remember: Testing is crucial for ensuring application quality. Take your time and test thoroughly!

