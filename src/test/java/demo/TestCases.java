package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */
   @Test
public void testCase01() {

    driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");

    // Name
    Wrappers.enterText(driver,
            By.xpath("(//input[@type='text'])[1]"), "Crio Learner");

    // Message with current epoch time
    long epoch = Instant.now().getEpochSecond();
    Wrappers.enterText(driver, By.tagName("textarea"),
            "I want to be the best QA Engineer! " + epoch);

    // Experience
   List<WebElement> radioButtons =
        driver.findElements(By.xpath("//*[@role='radio']"));

for (int i = 0; i < radioButtons.size(); i++) {
    if (i == 2) {
        radioButtons.get(i).click();
        break;
    }
}

    // Skills
    for (String skill : new String[]{"Java", "Selenium", "TestNG"}) {
        Wrappers.click(driver, By.xpath(
                "//*[@role='checkbox' and @data-answer-value='" + skill + "']"));
    }

    // Dropdown
    Wrappers.click(driver, By.xpath("//*[@role='listbox']"));
    Wrappers.click(driver, By.xpath(
            "//*[@role='option' and @data-value='YOUR_DROPDOWN_OPTION']"));

    // Date: seven days before today (month/day/year field)
    LocalDate date = LocalDate.now().minusDays(7);
    By dateLocator = By.cssSelector("input[type='date']");
    Wrappers.click(driver, dateLocator);

    WebElement dateField = driver.findElement(dateLocator);
    dateField.sendKeys(String.format("%02d", date.getMonthValue()));
    dateField.sendKeys(Keys.ARROW_RIGHT);
    dateField.sendKeys(String.format("%02d", date.getDayOfMonth()));
    dateField.sendKeys(Keys.ARROW_RIGHT);
    dateField.sendKeys(String.valueOf(date.getYear()));
    dateField.sendKeys(Keys.TAB);

    // Time: 07:30 (24-hour field)
    Wrappers.enterText(driver, By.cssSelector("input[aria-label='Hour']"), "07");
    Wrappers.enterText(driver, By.cssSelector("input[aria-label='Minute']"), "30");

    // Submit
    Wrappers.click(driver, By.xpath(
            "//*[@role='button'][.//span[normalize-space()='Submit']]"));

    // Print confirmation
    System.out.println(Wrappers.getText(driver, By.cssSelector(".vHW8K")));
}
     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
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