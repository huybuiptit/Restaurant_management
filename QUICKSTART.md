# Quick Start Guide - Restaurant Management System

## 🚀 Quick Setup (5 Minutes)

### Step 1: Database Setup (2 minutes)

1. Open MySQL command line or MySQL Workbench
2. Run this command:
   ```bash
   mysql -u root -p < database/schema.sql
   ```
   Enter your MySQL password when prompted.

3. Verify database created:
   ```sql
   mysql -u root -p
   USE restaurant_db;
   SHOW TABLES;
   ```

### Step 2: Configure Database Connection (1 minute)

Open `src/main/java/org/example/util/DBConnection.java` and update:

```java
private static final String DB_PASSWORD = "your_mysql_password";
```

### Step 3: Build & Deploy (2 minutes)

1. Build the project:
   ```bash
   mvn clean install
   ```

2. Deploy to Tomcat:
   - **Option A (Manual):** Copy `target/restaurant-management.war` to Tomcat's `webapps` folder
   - **Option B (IDE):** Run with Tomcat configuration in your IDE

3. Start Tomcat and visit:
   ```
   http://localhost:8080/restaurant-management/
   ```

## 🎯 Quick Test

### Test Module 1 - Customer Dish Search

1. Go to: http://localhost:8080/restaurant-management/customer/home
2. Click "Start Searching"
3. Search for "Phở" or leave empty to see all dishes
4. Click "View Details" on any dish

### Test Module 3 - Sale Staff Payment

1. Go to: http://localhost:8080/restaurant-management/saleStaff/home
2. Click "Start Processing"
3. Search for table "A1" or see all tables
4. Click "View Invoice" on Table A1
5. Click "Proceed to Payment"
6. Select a payment method (Cash/Credit Card/Bank Transfer)
7. Click "Confirm Payment"
8. See success message and print receipt

## 📊 Sample Data Included

- ✅ 10 Vietnamese dishes with images
- ✅ 8 restaurant tables
- ✅ 3 payment methods
- ✅ 2 sample invoices with orders
- ✅ Sample customers and staff

## 🔧 Troubleshooting

### Problem: "Connection refused" or "Cannot connect to database"
**Solution:**
```bash
# Check if MySQL is running
# Windows (XAMPP):
- Start XAMPP Control Panel
- Click "Start" next to MySQL

# Linux/Mac:
sudo systemctl start mysql
```

### Problem: Page shows "404 Not Found"
**Solution:**
```bash
# Check if WAR is deployed
# Look in: <TOMCAT_HOME>/webapps/
# Should see: restaurant-management/ folder

# Restart Tomcat
# Windows: <TOMCAT_HOME>/bin/shutdown.bat then startup.bat
# Linux/Mac: <TOMCAT_HOME>/bin/shutdown.sh then startup.sh
```

### Problem: Vietnamese characters show as "???"
**Solution:**
- Database already configured for UTF-8 in schema.sql
- Clear browser cache (Ctrl + F5)
- Check browser encoding is set to UTF-8

### Problem: CSS not loading
**Solution:**
```bash
# Clear browser cache: Ctrl + F5
# Or hard reload: Ctrl + Shift + R

# Verify file exists:
# Should be at: src/main/webapp/css/style.css

# Check Tomcat logs:
# <TOMCAT_HOME>/logs/catalina.out
```

## 🌐 Access URLs

| Module | URL |
|--------|-----|
| Home Page | http://localhost:8080/restaurant-management/ |
| Customer Portal | http://localhost:8080/restaurant-management/customer/home |
| Customer Search | http://localhost:8080/restaurant-management/searchDish |
| Sale Staff Portal | http://localhost:8080/restaurant-management/saleStaff/home |
| Sale Staff Payment | http://localhost:8080/restaurant-management/saleStaff/searchTable |

## 📱 Features Overview

### Module 1: Customer Dish Search
```
Customer Home → Search Dishes → View Details
     ↓              ↓              ↓
  Main Menu    Enter keyword   See full info
               See results     with price & image
```

### Module 3: Sale Staff Payment Processing
```
Staff Home → Search Table → View Invoice → Select Payment → Confirm
    ↓            ↓             ↓              ↓              ↓
Dashboard   Find table     See dishes    Choose method   Success!
            by name        & total       (Cash/Card)     Print receipt
```

## 💡 Tips

1. **For Development:**
   - Use IDE (IntelliJ/Eclipse) for easier debugging
   - Enable "Hot Swap" for faster development
   - Check Tomcat logs for errors

2. **For Testing:**
   - Use different browsers to test responsiveness
   - Test on mobile devices (responsive design included)
   - Try searching with Vietnamese characters: "Phở", "Bún"

3. **Database:**
   - Sample data included for testing
   - Can add more dishes using INSERT statements
   - Schema supports full restaurant operations

## 🎨 Project Highlights

✅ **Modern UI** - Gradient designs, smooth animations
✅ **Responsive** - Works on desktop, tablet, mobile
✅ **Vietnamese Support** - UTF-8 throughout
✅ **Production Ready** - MVC architecture, error handling
✅ **Well Documented** - Code comments, README, database docs

## 📚 Next Steps

After successful setup:

1. ✅ Test both modules thoroughly
2. ✅ Explore the codebase structure
3. ✅ Review database schema
4. ✅ Customize as needed for your requirements
5. ✅ Add additional features (booking, online ordering, etc.)

## 🆘 Need Help?

1. Check main README.md for detailed information
2. Review database/README.md for database setup
3. Look at code comments in Java files
4. Check Tomcat logs: `<TOMCAT_HOME>/logs/catalina.out`

## ✅ Checklist

Before running the application:

- [ ] MySQL installed and running
- [ ] Database `restaurant_db` created with sample data
- [ ] Database password configured in `DBConnection.java`
- [ ] Maven build successful (`mvn clean install`)
- [ ] Tomcat installed (version 9.0+)
- [ ] WAR file deployed to Tomcat webapps
- [ ] Tomcat started successfully
- [ ] Can access http://localhost:8080/restaurant-management/

---

**Ready to go!** 🚀 Visit http://localhost:8080/restaurant-management/ to start using the application.

