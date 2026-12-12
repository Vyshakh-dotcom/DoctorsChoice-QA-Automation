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
![Maven build success](Screenshot%202026-12-12%20202151.png)
![Final test execution summary](Screenshot%202026-12-12%20202401.png)
