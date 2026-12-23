package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TransferPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private static final Logger logger = LogManager.getLogger(TransferPage.class);

    private final By transferFundsLink = By.linkText("Transfer Funds");
    private final By amountField = By.id("amount");
    private final By fromAccountSelect = By.id("fromAccountId");
    private final By toAccountSelect = By.id("toAccountId");
    private final By fromAccountOptions = By.cssSelector("#fromAccountId option");
    private final By transferButton = By.cssSelector("input[value='Transfer']");
    private final By resultTitle = By.cssSelector("#showResult h1.title");
    private final By resultMessage = By.cssSelector("#showResult p");
    private final By errorTitle = By.cssSelector("#showError h1.title");

    public TransferPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        logger.info("Opening Transfer Funds page...");
        wait.until(ExpectedConditions.elementToBeClickable(transferFundsLink)).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(fromAccountOptions));

        String fromAcc = new Select(driver.findElement(fromAccountSelect)).getFirstSelectedOption().getText();
        String toAcc = new Select(driver.findElement(toAccountSelect)).getFirstSelectedOption().getText();
        logger.info("Transfer Funds page loaded. From Account: {}, To Account: {}", fromAcc, toAcc);
    }

    public void enterAmount(String amount) {
        logger.info("Entering transfer amount: {}", amount);
        wait.until(ExpectedConditions.visibilityOfElementLocated(amountField)).clear();
        driver.findElement(amountField).sendKeys(amount);
    }

    public void submit() {
        logger.info("Clicking Transfer button.");
        driver.findElement(transferButton).click();
    }

    public String getStatus() {
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(resultTitle),
                ExpectedConditions.visibilityOfElementLocated(errorTitle)
        ));

        if (!driver.findElements(resultTitle).isEmpty() && driver.findElement(resultTitle).isDisplayed()) {
            String status = driver.findElement(resultTitle).getText().trim();
            String details = driver.findElement(resultMessage).getText().trim();
            logger.info("UI displayed status: '{}' | Details: '{}'", status, details);
            return status;
        }

        String error = driver.findElement(errorTitle).getText().trim();
        logger.info("UI displayed error status: '{}'", error);
        return error;
    }
}