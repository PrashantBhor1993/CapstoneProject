package com.automation.nse.tests;

import com.automation.nse.pages.StockPage;
import com.automation.nse.utils.ReportManager;
import com.automation.nse.utils.StockTestData;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StockTest {

    private WebDriver driver;
    private StockPage stockPage;
    private ExtentTest test;
    private StockTestData testData;

    @BeforeClass
    @Parameters({"browser", "stockName"})
    public void setUp(String browser, String testDataFile) throws Exception {
        if (browser.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            System.setProperty("webdriver.edge.driver", "C:\\Drivers\\msedgedriver.exe");
            driver = new EdgeDriver();
        } else {
            throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        driver.manage().window().maximize();
        driver.get("https://www.nseindia.com/");

        stockPage = new StockPage(driver);
        testData = StockTestData.load("src/test/resources/test-data/stockData.json");
        test = ReportManager.createTest(browser + " - Verify " + testData.stockName + " Stock details");
    }

    @Test
    public void verifyStockDetails() throws InterruptedException {
        stockPage.searchStock(testData.stockName);
        test.info("Searched for stock: " + testData.stockName);

        // Fetch stock details
        String name = stockPage.getStockName();
        double currentPrice = Double.parseDouble(stockPage.getCurrentPrice());
        double high52 = Double.parseDouble(stockPage.get52WeekHigh());
        double low52 = Double.parseDouble(stockPage.get52WeekLow());

        double jsonHigh = testData.expected52WeekHigh;
        double jsonLow = testData.expected52WeekLow;
        double jsonprice=testData.expectedCurrentPrice;
        String stockName= testData.stockName;

        // Print JSON values
        System.out.println("Stock Name  : " + name);
        System.out.println("Expected Price  : " + jsonprice);
        System.out.println("Expected 52-week High: " + jsonHigh);
        System.out.println("Expected 52-week Low : " + jsonLow);

        // Print actual UI values
        System.out.println("Stock Name  : " + name);
        System.out.println("Current Price  : " + currentPrice);
        System.out.println("Actual 52-week High  : " + high52);
        System.out.println("Actual 52-week Low   : " + low52);

        test.info("Stock Name: " + name);
        test.info("Current Price: " + currentPrice);
        test.info("52 Week High: " + high52);
        test.info("52 Week Low: " + low52);

        try {
            Assert.assertTrue(name.toUpperCase().contains(testData.stockName.toUpperCase()),
                    "Stock Name mismatch");
            Assert.assertEquals(high52, testData.expected52WeekHigh, 0.01,
                    "52 Week High mismatch");
            Assert.assertEquals(low52, testData.expected52WeekLow, 0.01,
                    "52 Week Low mismatch");
            String passScreenshot = ReportManager.captureScreenshot(
                    driver, testData.stockName + "_Pass_" + System.currentTimeMillis());
            test.pass("Stock verified successfully")
                    .addScreenCaptureFromPath(passScreenshot);

        } catch (AssertionError e) {
            // Screenshot for FAIL
            String failScreenshot = ReportManager.captureScreenshot(
                    driver, testData.stockName + "_Fail_" + System.currentTimeMillis());
            test.fail("Stock verification failed")
                    .addScreenCaptureFromPath(failScreenshot);
            throw e;
        }
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        ReportManager.flushReport(); // flush ExtentReport to file
    }
}
