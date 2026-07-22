package test;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TextBox extends BaseTest {

    @Test
    public void Textbox() {

        SoftAssert softAssert = new SoftAssert();

        driver.get("https://demoqa.com/text-box");

        driver.findElement(By.id("userName")).sendKeys("Arjun");
        driver.findElement(By.id("userEmail")).sendKeys("arjun123@gmail.com");
        driver.findElement(By.id("currentAddress")).sendKeys("Trivandrum");
        driver.findElement(By.id("permanentAddress")).sendKeys("Kerala");

        driver.findElement(By.id("submit")).click();

        String outputText = driver.findElement(By.id("output")).getText();

        System.out.println(outputText);

        softAssert.assertTrue(outputText.contains("Arjun"));
        softAssert.assertTrue(outputText.contains("arjun123@gmail.com"));
        softAssert.assertTrue(outputText.contains("Trivandrum"));
        softAssert.assertTrue(outputText.contains("Kerala"));

        softAssert.assertAll();
    }
}