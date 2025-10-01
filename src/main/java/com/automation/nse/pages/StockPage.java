package com.automation.nse.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class StockPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public StockPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Locators
    private By searchBox = By.cssSelector("input.rbt-input-main.form-control.rbt-input");
    private By stockName = By.xpath("//a[@data-nse-translate='symbol']");
    private By currentPrice = By.xpath("//span[@id='quoteLtp']");
    private By week52High = By.xpath("//span[contains(text(),'52 Week High')]/ancestor::td/following-sibling::td/span");
    private By week52Low = By.xpath("//span[contains(text(),'52 Week Low')]/ancestor::td/following-sibling::td/span");
    private By closePopup = By.xpath("//*[@class='btn-close']");

    // Search for stock
    public void searchStock(String stockSymbol) throws InterruptedException {
        // Handle popup if present
        try {
            WebElement closeBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(closePopup));
            closeBtn.click();
        } catch (Exception e) {
            System.out.println("No popup displayed, continuing...");
        }

        WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
        searchInput.click();
        searchInput.clear();
        searchInput.sendKeys(stockSymbol);

        // Wait for suggestions
        Thread.sleep(800);

        // Select first suggestion
        searchInput.sendKeys(Keys.ARROW_DOWN);
        searchInput.sendKeys(Keys.ENTER);
    }

    // Get stock details
    public String getStockName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(stockName)).getText();
    }

    public String getCurrentPrice() {
        return cleanNumber(wait.until(ExpectedConditions.visibilityOfElementLocated(currentPrice)).getText());
    }

    public String get52WeekHigh() {
        return cleanNumber(wait.until(ExpectedConditions.visibilityOfElementLocated(week52High)).getText());
    }

    public String get52WeekLow() {
        return cleanNumber(wait.until(ExpectedConditions.visibilityOfElementLocated(week52Low)).getText());
    }

    // Utility: clean numbers (remove commas, spaces, etc.)
    private String cleanNumber(String value) {
        return value.replaceAll("[^0-9.]", "").trim();
    }

    // Scroll into view
    public void scrollIntoView(By locator) {
        WebElement element = driver.findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
    }
}
