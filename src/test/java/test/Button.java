package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Button extends BaseTest {

    @Test
    public void DoubleClick() {

        SoftAssert softAssert = new SoftAssert();
        driver.get("https://demoqa.com/buttons");

        WebElement doubleClick = driver.findElement(By.id("doubleClickBtn"));
        Actions actions = new Actions(driver);
        actions.doubleClick(doubleClick).perform();

        String message = driver.findElement(By.id("doubleClickMessage")).getText();
        System.out.println(message);
        softAssert.assertEquals(message, "You have done a double click");
        softAssert.assertAll();
    }

    @Test
    public void RightClick() {

        SoftAssert softAssert = new SoftAssert();
        driver.get("https://demoqa.com/buttons");

        WebElement rightClick = driver.findElement(By.id("rightClickBtn"));
        Actions actions = new Actions(driver);
        actions.contextClick(rightClick).perform();

        String message = driver.findElement(By.id("rightClickMessage")).getText();
        System.out.println(message);
        softAssert.assertEquals(message, "You have done a right click");
        softAssert.assertAll();
    }
    @Test
    public void ClickMe() {

        SoftAssert softAssert = new SoftAssert();
        driver.get("https://demoqa.com/buttons");

        driver.findElement(By.xpath("//button[text()='Click Me']")).click();

        String message = driver.findElement(By.id("dynamicClickMessage")).getText();
        System.out.println(message);
        softAssert.assertEquals(message, "You have done a dynamic click");
        softAssert.assertAll();
    }

}