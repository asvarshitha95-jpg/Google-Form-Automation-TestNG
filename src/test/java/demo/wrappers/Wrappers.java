package demo.wrappers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import java.util.List;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;

public class Wrappers {

public static void openForm(WebDriver driver) {
    driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
}

    public static void enterText(WebDriver driver, By locator, String text) {
        try {
            WebElement element = driver.findElement(locator);
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Approach 1
    public static void radioButton(ChromeDriver driver, String radioButtonText) {
        try {
            WebElement element = driver.findElement(
                    By.xpath("//span[contains(text(),'" + radioButtonText + "')]"));
            element.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void checkBox(ChromeDriver driver, String checkboxText) {
        try {
            WebElement element = driver.findElement(
                    By.xpath("//span[contains(text(),'" + checkboxText + "')]"));
            element.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Aproach 2
    public static void dropDownClickByLoop(List<WebElement> elements,String dropDownText){
        try{
            for(WebElement element:elements){
                if(element.getText().equals(dropDownText)){
                    element.click();
                    break;
                }
            }
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void clickOnElement(ChromeDriver driver, WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", element);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getdateSevenDaysAgo(int days) {
        LocalDate currentDate = LocalDate.now(); // current date and time
        // Subtract 7 days
        LocalDate dateMinus7Days = currentDate.minusDays(days); // Get 7 days ago date and time
        // Define the desired format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        // Format the current date
        String formattedDate = dateMinus7Days.format(formatter);

        System.out.println(formattedDate); // logging

        return formattedDate;
    }

    public static String getEpochTimeAsString(){
        // create epoch time string
        long epochTime = System.currentTimeMillis()/1000;
        String epochTimeString = String.valueOf(epochTime);
        return epochTimeString;
    }
}