🌐 Drishti IAS – UI Automation Project

Automated UI appearance & UI functionality testing of the Drishti IAS Website:
🔗 https://www.drishtiias.com/

Using Selenium (Java) ⚙️

⭐ 1. Project Overview

This automation project validates the UI layout, scrolling behavior, visual appearance, and element visibility of the Drishti IAS English portal.

✔️ The test performs:

🔽 Complete homepage scrolling

📸 Screenshot capturing at different scroll positions

🧭 Navigation to key sections (Prelims → Syllabus → Target)

👀 UI visibility validation

📏 End-of-page detection using JavaScript

🔄 Continuous UI monitoring after each page refresh

🎯 The primary goal is to ensure the UI is stable, elements load correctly, and visual flow is consistent across the full page.

📄 2. Pages & UI Areas Covered
🏠 2.1 Home Page (https://www.drishtiias.com/eng
)

The automation covers:

🚀 Opening the Home page

🧩 Validating primary menus

📌 Navigating to “Prelims” section

📘 Clicking “Syllabus & Strategy”

🎯 Clicking “Target Prelims”

⬇️ Full page scrolling

📷 Capturing the UI at every scroll step

🔃 Refresh-after-scroll behavior validation

🪟 Detecting the end of the page using JavaScript viewport logic

🌗 2.2 Prelims Section UI

From the homepage:

✳️ “Prelims” button expands the relevant section

📝 All major links and UI elements are visually validated

📸 Screenshot captures ensure correct layout and visibility

📚 2.3 Syllabus & Strategy UI

✔️ Validates the Syllabus section

✔️ Ensures the page loads correctly

📷 Captures screenshot for UI verification

🎯 2.4 Target Prelims UI

🔍 Verifies redirection to UPSC Prelims Syllabus page

👁️ Confirms UI appearance and content visibility

🛠️ 3. Tools & Technologies

☕ Java (JDK 24)

🧪 Selenium (3.141.59)

🧷 TestNG (7.11.0)

🧱 Page Object Model (POM) Framework

⚡ JavaScript Executor

🖥️ ChromeDriver

📂 4. Project Structure
📁 4.1 SRC Folder (Main Code Directory)

Contains the following 4 key packages:

1. AllTest Package

Contains main test class:

🧪 UI_Test
✔ Performs full UI visibility + scrolling + screenshot automation.

2. Repository Package (Page Object Classes)

Contains element locator classes:

📌 myRepo
Stores all web element XPaths for:

🏠 Homepage

🌗 Prelims

📘 Syllabus

🎯 Target

🔚 End-of-page detection element

3. Assertions Package

Contains assertion logic:

✔️ Assertions
Includes reusable UI assertion methods such as:

👁️ verify visibility

🖱️ verify clickable

🏷️ verify title

🔤 verify text

🌐 verify URL

🔎 general boolean assertions

4. Common Methods Package

🔧 Common_Meath
Contains common reusable functions:

🚀 Launch browser

🌐 Load application

↕️ Scroll using JavaScript

📸 Screenshot capturing

👁️ Check if element is inside viewport

🖼️ 5. Screenshots Folder

📂 Contains multiple auto-generated scrolling screenshots

▶️ 6. Test Execution

🧪 Tests run using TestNG

🧵 Tests executed from UI_Test class

⚡ JavaScript Executor used for scroll + end-of-page detection

📊 7. HTML Report

Generated TestNG HTML report stored in:
📁 HTML_Report Folder

🧪 8. Sample Test Cases

🚀 Application launch validation

👁️ Homepage element visibility

📌 Prelims → Syllabus → Target navigation

↕️ Full page scroll behavior

📸 Screenshot capturing

🪟 End-of-page detection

🔄 Page refresh validation

🧩 UI stability verification

👤 9. Author

Name: ⭐ Anshul Sahu
Role: 🧪 QA Automation Engineer
