# Doctor's Choice – QA Automation Capstone

Manual and Selenium automation testing of https://thedrchoice.com/

## Tech Stack
Java 21, Selenium WebDriver 4.27, TestNG 7.10, Maven, Microsoft Edge

## Structure
- `src/test/java/base` – BaseTest (browser setup and teardown)
- `src/test/java/pages` – Page Object classes
- `src/test/java/tests` – Test classes
- `testng.xml` – Suite file
- `docs/` – QA workbook (test cases, plan, defects, summary)

## How to run
1. Install JDK 21 and Microsoft Edge
2. Update the login email and password in `LoginTest.java`
3. Run `mvn test`

## Results
7 automated tests executed: 7 passed, 0 failed.
## Test Run Evidence
![Maven build success](screenshots/01_maven_build_success.png)
![TestNG report](screenshots/02_testng_report.png)
