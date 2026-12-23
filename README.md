# AI-Assisted QA Automation & Bug Reporting (ParaBank)

A practical QA workflow that combines **Selenium + TestNG + Log4j2** automation with **GitHub Copilot Chat** inside IntelliJ IDEA to accelerate failure log analysis and draft structured bug reports for **Jira** — keeping a **Human-in-the-Loop** verification step before reporting.

## Workflow Overview

1. **Automated Test Execution:** Run UI tests on [ParaBank](https://parabank.parasoft.com/parabank/index.htm) using Selenium WebDriver, TestNG, and the Page Object Model (POM).
2. **Structured Logging:** Capture execution steps, UI outputs, and assertion failures automatically in `logs/execution.log` using Log4j2.
3. **AI-Assisted Failure Analysis:** Pass the failing test file (`MoneyTransferTest.java`) and `logs/execution.log` into GitHub Copilot Chat inside IntelliJ IDEA with a strict no-assumptions prompt.
4. **Human-in-the-Loop Review:** Manually verify the defect, inspect missing environment/balance context flagged by Copilot, reproduce edge cases (e.g., checking account balances and same-account vs. different-account transfers), and refine the final report.
5. **Bug Tracking:** Log the verified issue in **Jira** as a structured `Bug` work item with a highlighted screenshot and relevant logs.

## Tech Stack

- **Language & Build:** Java (JDK 27), Maven
- **UI Automation:** Selenium WebDriver (`4.27.0`), TestNG (`7.10.2`)
- **Logging:** Log4j2 (`2.24.3`)
- **AI Assistant:** GitHub Copilot Chat in IntelliJ IDEA (`MAI Code 2 Flash`)
- **Bug Tracking:** Jira (Scrum)

## Project Structure

```text
ai-assisted-qa-automation/
├── logs/
│   └── execution.log          # Recorded execution steps and failure stack trace
├── src/test/
│   ├── java/
│   │   ├── pages/
│   │   │   ├── LoginPage.java
│   │   │   └── TransferPage.java
│   │   ├── tests/
│   │   │   └── MoneyTransferTest.java
│   │   └── utils/
│   │       └── BaseTest.java
│   └── resources/
│       └── log4j2.xml
├── pom.xml
└── README.md
```

## Real Defect Caught: Negative Money Transfer Accepted

- **Test:** `tests.MoneyTransferTest#verifyNegativeMoneyTransferIsRejected`
- **Action:** Logged in with a demo account (`qa_demo_user1`), opened **Transfer Funds**, entered `-100`, and clicked **Transfer**.
- **Expected Result:** Reject the negative amount and display `Error!`.
- **Actual Result:** Accepted the transfer and displayed `Transfer Complete!` with details: `-$100.00 has been transferred from account #24888 to account #24888.`
- **Failure Location:** Line 21 assertion failure (amount entered on line 18, submitted on line 19).

### Prompt Used in GitHub Copilot Chat

```text
Analyze the provided test execution logs and related test code, identify the failure and its possible cause, and generate a structured bug report including:

- Bug Summary
- Description
- Failure Location (Class, Method, Line Number)
- Steps to Reproduce
- Expected Result
- Actual Result
- Relevant Error Logs

Flag any missing information and do not make assumptions.
```

## What Human Review Caught Beyond the AI Output

- Removed unnecessary project-structure text before posting to Jira.
- Flagged that the transfer occurred from account `#24888` to itself (`#24888`), indicating a need to also verify transfers between two distinct accounts.
- Added the missing details Copilot explicitly flagged (OS, Chrome version, severity/priority, manual balance verification in **Accounts Overview**, and a highlighted UI screenshot).

## How to Run Locally

1. Clone this repository.
2. Register a temporary demo account on [ParaBank](https://parabank.parasoft.com/parabank/register.htm).
3. Update the demo credentials in `src/test/java/tests/MoneyTransferTest.java`.
4. Run the test from IntelliJ IDEA (or via `mvn test`).
5. Inspect the generated execution log at `logs/execution.log`.

> **Note:** `qa_demo_user1` is a temporary demo credential used only against ParaBank's public sandbox environment. Never commit real credentials to version control.