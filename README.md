# STQA Exam — Portfolio Automated Testing Suite

Automated UI and End-to-End testing suite for the **Ameya Sagwekar Portfolio** (`https://portfolio-two-taupe-32hpsrfh8d.vercel.app/`), built with **Selenium 4 (Java + JUnit 5 + Maven)**, **Cypress**, and a **Jenkins CI/CD Pipeline**.

---

## Tech Stack

- **Selenium 4 (`4.27.0`)** + **JUnit 5 (`5.11.4`)** + **Maven** — Functional & UI automation (uses built-in Selenium Manager for ChromeDriver)
- **Cypress (`13.17.0`)** — End-to-End keyboard & Command Palette testing
- **Jenkins (`Jenkinsfile`)** — Declarative CI/CD pipeline with JUnit test reporting

---

## Project Structure

```text
STQA_Exam/
├── src/test/java/com/ameya/portfolio/
│   └── PortfolioSeleniumTests.java   # 5 Selenium + JUnit 5 test cases
├── cypress/e2e/
│   └── command_palette.cy.js         # 1 Cypress E2E test case
├── cypress.config.js                 # Cypress configuration
├── package.json                      # Node.js / Cypress scripts
├── pom.xml                           # Maven dependencies & Surefire plugin
├── Jenkinsfile                       # Jenkins CI/CD pipeline
├── VIVA_WALKTHROUGH.md               # Detailed test walkthrough & Viva script
├── PortfolioSeleniumTest.md          # Word-by-word explanation of Selenium tests
└── POM.md                            # Word-by-word explanation of pom.xml
```

---

## Test Cases Covered

### Selenium (`PortfolioSeleniumTests.java`)
1. **Navigation Bar Links & Section Scrolling** — Verifies `#about`, `#skills`, `#projects`, `#achievements`, and `#contact` links and viewport scrolling.
2. **Project Category Filtering** — Tests `ALL`, `FULL STACK`, `WEB`, `BLOCKCHAIN`, and `SYSTEMS` filter buttons.
3. **Flagship Project Tab Switching & Case Study Modal** — Switches `METRICS` / `CODE CORE` tabs and opens/closes the `VIEW CASE STUDY` modal.
4. **Resume Modal Viewer, Download Link & Close** — Opens the Resume modal, verifies the PDF `<iframe>`, `OPEN FULL PAGE`, and `DOWNLOAD PDF` links, and closes it.
5. **Contact Form Validation & Submission** — Verifies HTML5 required-field validation on empty submit and submission confirmation with valid input.

### Cypress (`command_palette.cy.js`)
6. **Command Palette Search, Keyboard Navigation & Redirection** — Opens the Command Palette (`Cmd+K`), filters for `Projects`, navigates with `ArrowDown` + `Enter`, and verifies redirection to `#projects`.

---

## How to Run

### 1. Selenium Tests (IntelliJ IDEA or Maven)
- **IntelliJ IDEA:** Open `PortfolioSeleniumTests.java` and click the green **▶** icon next to the class name.
- **CLI:**
  ```bash
  mvn test
  ```

### 2. Cypress Test
Install dependencies once:
```bash
npm install
```
Run in interactive Chrome runner:
```bash
npm run cy:open
```
Or run headlessly:
```bash
npm run cy:run
```

### 3. Jenkins CI/CD
Create a **Pipeline** job in Jenkins pointing to `https://github.com/Ameya48/STQA_Exam.git` with Script Path `Jenkinsfile` and click **Build Now**.
