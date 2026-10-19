package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.List;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
   

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow testCase01 testCase02... format or what is provided in instructions
         
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */

    @Test
    public void testCase01() throws InterruptedException {
        Wrappers.openForm(driver);

        // Enter name
        By nameInputBox = By.xpath("//div[contains(@class,'k3kHxc')]//input");

        Thread.sleep(3000);
        Wrappers.enterText(driver, nameInputBox, "Crio Learner");

        // Enter practicing automation text
        By practicingAutomationTextArea =
                By.xpath("//textarea[contains(@class,'tL9Q4c')]");

        String practicingAutomationText =
                "I want to be the best QA Engineer!";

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

        // Open dropdown
        WebElement dropDoWebElement = driver.findElement(
                By.xpath("//span[normalize-space()='Choose']"));

        Thread.sleep(3000);
        Wrappers.clickOnElement(driver, dropDoWebElement);

        // Select dropdown option
        List<WebElement> dropDownList = driver.findElements(
                By.xpath("//*[@role='option']"));

        Wrappers.dropDownClickByLoop(dropDownList, "Mr");

        // Enter date from seven days ago
        By dateInputBox =
                By.xpath("//div[contains(@class,'A6uyJd')]//input");

        String sevenDaysAgoDate = Wrappers.getdateSevenDaysAgo(7);

        Thread.sleep(3000);
        Wrappers.enterText(driver, dateInputBox, sevenDaysAgoDate);

        // Enter time
        By hourElement = By.xpath("//input[@aria-label='Hour']");
        By minElement = By.xpath("//input[@aria-label='Minute']");

        Wrappers.enterText(driver, hourElement, "07");
        Wrappers.enterText(driver, minElement, "30");

        // Submit form
        WebElement submitBtn = driver.findElement(
                By.xpath("//div[@class='lRwqcd']/div"));

        Wrappers.clickOnElement(driver, submitBtn);

        // Verify success message
        Thread.sleep(3000);

        WebElement successMsgElement = driver.findElement(
                By.xpath("//div[contains(@class,'vHW')]"));

        System.out.println(successMsgElement.getText());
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
    