package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;


// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    @Test
    public void testCase01() throws InterruptedException {
        System.out.println("Start : TestCase01");
        driver.get("https://www.flipkart.com");
        Thread.sleep(3000);
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        Wrappers.searchProduct(driver, "Washing Machine");
        Thread.sleep(3000);
        Wrappers.sortByPopularity(driver);
        Thread.sleep(3000);
        Wrappers.countItemsWithRatingLessThanOrEqual(driver, 4);
        System.out.println("End : TestCase01");
    }

    @Test
    public void testCase02() throws InterruptedException {
        System.out.println("Start : TestCase02");
        driver.get("https://www.flipkart.com");
        Thread.sleep(3000);
        Wrappers.searchProduct(driver, "iPhone");
        Thread.sleep(3000);
        Wrappers.printItemsWithDiscount(driver, 17);
        System.out.println("End : TestCase02");
    }

    @Test
    public void testCase03() throws InterruptedException {
        System.out.println("Start : TestCase03");
        driver.get("https://www.flipkart.com");
        Thread.sleep(3000);
        Wrappers.searchProduct(driver, "Coffee Mug");
        Thread.sleep(3000);
        Wrappers.filterByRatingAndPrintTopReviewed(driver, 4.0, 5);
        System.out.println("End : TestCase03");
    }

    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
       driver.close();
        driver.quit();

    }
}