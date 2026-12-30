package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;
import org.testng.Assert;
import org.testng.Reporter;
import org.openqa.selenium.TimeoutException;
import org.testng.Reporter;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     * 
     * /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow testCase01 testCase02... format or what is provided in instructions
     * 
     * /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */

    @Test
    public void testCase01() throws InterruptedException {
        Wrappers.openForm(driver);

        // Enter name
        By nameInputBox = By.xpath("//div[contains(@class,'k3kHxc')]//input");

        Thread.sleep(3000);
        Wrappers.enterText(driver, nameInputBox, "Crio Learner");

        // Enter practicing automation text
        By practicingAutomationTextArea = By.xpath("//textarea[contains(@class,'tL9Q4c')]");

        String practicingAutomationText = "I want to be the best QA Engineer!";

        String epochTimeString = Wrappers.getEpochTimeAsString();

        Wrappers.enterText(
                driver,
                practicingAutomationTextArea,
                practicingAutomationText + " " + epochTimeString);

        // Select radio button
        Thread.sleep(3000);
        Wrappers.radioButton(driver, "6 - 10");

        // Select checkboxes
        Thread.sleep(3000);
        Wrappers.checkBox(driver, "Java");
        Wrappers.checkBox(driver, "Selenium");
        Wrappers.checkBox(driver, "TestNG");

        // // Open dropdown
WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

WebElement dropdown = wait.until(
    ExpectedConditions.elementToBeClickable(
        By.xpath("//div[@jsname='LgbsSe']//span[normalize-space()='Choose']")));

dropdown.click();

Thread.sleep(2000);
WebElement mrOption = wait.until(
    ExpectedConditions.elementToBeClickable(
        By.xpath("(//span[@class='vRMGwf oJeWuf' and normalize-space()='Mr'])[last()]")));

mrOption.click();
Thread.sleep(2000);

wait.until(ExpectedConditions.attributeToBe(
    By.xpath("//div[@jsname='LgbsSe']//div[@data-value='Mr']"),
    "aria-selected", "true"));
    System.out.println("Dropdown selected: Mr");
       
    
    // Enter date from seven days ago
        LocalDate date = LocalDate.now().minusDays(7);

        String sevenDaysAgoDate = date.format(
                DateTimeFormatter.ofPattern("MMddyyyy"));

        WebElement dateInputBox = driver.findElement(
                By.xpath("//input[@type='date']"));

        dateInputBox.sendKeys(sevenDaysAgoDate);
        dateInputBox.sendKeys(Keys.TAB);

        Assert.assertEquals(
                dateInputBox.getAttribute("value"),
                date.toString());
                System.out.println("Date entered: " + dateInputBox.getDomProperty("value"));

        By hourElement = By.xpath("//input[@aria-label='Hour']");
        By minElement = By.xpath("//input[@aria-label='Minute']");
        System.out.println("Date entered: " + dateInputBox.getDomProperty("value"));

        Wrappers.enterText(driver, hourElement, "07");
        Wrappers.enterText(driver, minElement, "30");

        // Submit form
        WebElement submitBtn = driver.findElement(
                By.xpath("//div[@class='lRwqcd']/div"));

        Wrappers.clickOnElement(driver, submitBtn);

        Thread.sleep(3000);

      try {

    WebElement successMsgElement = wait.until(
        ExpectedConditions.visibilityOfElementLocated(
            By.cssSelector("div.vHW8K")));

    Reporter.log(successMsgElement.getText(), true);
    System.out.println(successMsgElement.getText());

} catch (TimeoutException e) {

    Reporter.log(driver.findElement(By.tagName("body")).getText(), true);

    throw new RuntimeException("Confirmation message not found", e);
}
}

    @BeforeTest
    public void startBrowser() {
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
    public void endTest() {
        driver.close();
        driver.quit();

    }
}
