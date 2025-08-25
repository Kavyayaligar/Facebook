Project: Facebook Login Automation with Playwright & TestNG

This project automates Facebook login testing using Playwright (Java) and TestNG with a Page Object Model (POM) design. Test data such as usernames and passwords are read dynamically from an Excel file, making the framework reusable across different environments (e.g., prod, stage, uat).

🚀 Features

Environment-based URL handling – URLs are managed centrally in urls class.

Excel-driven test data – Credentials are read from an Excel sheet via ExcelReader.

Reusable Page Object Model (POM) – FacebookPOM class contains all locators and actions for the Facebook login page.

TestNG integration – Ensures structured test execution with annotations (@BeforeMethod, @Test, @AfterMethod).

Playwright setup – Launches browser in non-headless mode with a delay (SlowMo) for visibility.

🧪 Test Cases Implemented

Valid Login – Logs in with correct credentials and verifies the page title.

Invalid Password – Attempts login with an incorrect password and validates the error message.

Forgot Password Navigation – Verifies redirection to the password recovery page.

Login Page UI Validation – Ensures essential UI elements are present before login.

⚙️ Tech Stack

Java (Test automation framework)

Playwright (Browser automation)

TestNG (Test framework & assertions)

ExcelReader (Apache POI) (Externalized test data)

📂 Project Structure
Facebooklogin.java     → Main test class  
FacebookPOM.java       → Page Object Model for Facebook login page  
ExcelReader.java       → Utility for fetching test data from Excel  
urls.java              → Utility for managing environment-specific URLs  

🔑 How It Helps

✅ Centralized test data management
✅ Cleaner, maintainable code with POM
✅ Scalable to multiple environments without hardcoding
✅ Automated regression checks for Facebook login flow.
