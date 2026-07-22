package test;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Links extends BaseTest {

    @Test
    public void verifyLinks() {

        SoftAssert softAssert = new SoftAssert();

        driver.get("https://demoqa.com/links");

        String parentWindow = driver.getWindowHandle();
        driver.findElement(By.id("simpleLink")).click();
        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        System.out.println("New Tab Title : " + driver.getTitle());
        driver.switchTo().window(parentWindow);
        System.out.println("Parent Tab Title : " + driver.getTitle());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        driver.findElement(By.id("created")).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("linkResponse"), "Created"));
        String responsecode = driver.findElement(By.id("linkResponse")).getText();
        System.out.println(responsecode);
        softAssert.assertTrue(responsecode.contains("201"));
        softAssert.assertTrue(responsecode.contains("Created"));

        driver.findElement(By.id("no-content")).click();

        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("linkResponse"), "No Content"));
        softAssert.assertTrue(driver.findElement(By.id("linkResponse")).getText().contains("204"));
        softAssert.assertTrue(driver.findElement(By.id("linkResponse")).getText().contains("No Content"));

        driver.findElement(By.id("moved")).click();

        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("linkResponse"), "Moved"));
        softAssert.assertTrue(driver.findElement(By.id("linkResponse")).getText().contains("301"));
        softAssert.assertTrue(driver.findElement(By.id("linkResponse")).getText().contains("Moved"));

        driver.findElement(By.id("bad-request")).click();

        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("linkResponse"), "Bad Request"));
        softAssert.assertTrue(driver.findElement(By.id("linkResponse")).getText().contains("400"));
        softAssert.assertTrue(driver.findElement(By.id("linkResponse")).getText().contains("Bad Request"));

        softAssert.assertAll();
    }
}