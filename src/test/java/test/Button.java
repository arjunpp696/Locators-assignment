package test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Button extends BaseTest {

    @Test
    public void DoubleClick() {

        SoftAssert softAssert = new SoftAssert();
        driver.get("https://demoqa.com/buttons");

        Actions actions = new Actions(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));


        WebElement doubleClick = driver.findElement(By.id("doubleClickBtn"));
        actions.doubleClick(doubleClick).perform();

        String message = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(By.id("doubleClickMessage")))
                .getText();

        System.out.println(message);
        softAssert.assertEquals(message, "You have done a double click");
        softAssert.assertAll();
    }

    @Test
    public void RightClick() {

        SoftAssert softAssert = new SoftAssert();
        driver.get("https://demoqa.com/buttons");

        Actions actions = new Actions(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        WebElement rightClick = driver.findElement(By.id("rightClickBtn"));
        actions.contextClick(rightClick).perform();

        String message = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(By.id("rightClickMessage")))
                .getText();

        System.out.println(message);
        softAssert.assertEquals(message, "You have done a right click");
        softAssert.assertAll();
    }

    @Test
    public void ClickMe() {

        SoftAssert softAssert = new SoftAssert();
        driver.get("https://demoqa.com/buttons");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        driver.findElement(By.xpath("//button[text()='Click Me']")).click();

        String message = wait.until(
                        ExpectedConditions.visibilityOfElementLocated(By.id("dynamicClickMessage")))
                .getText();

        System.out.println(message);
        softAssert.assertEquals(message, "You have done a dynamic click");
        softAssert.assertAll();
    }
}