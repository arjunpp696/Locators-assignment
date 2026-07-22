package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class RadioButton extends BaseTest {

    @Test
    public void verifyRadioButtons() {

        SoftAssert softAssert = new SoftAssert();

        driver.get("https://demoqa.com/radio-button");

        driver.findElement(By.xpath("//label[@for='yesRadio']")).click();

        WebElement result = driver.findElement(By.className("mt-3"));
        System.out.println(result.getText());
        softAssert.assertEquals(result.getText(), "You have selected Yes");

        driver.findElement(By.xpath("//label[@for='impressiveRadio']")).click();
        System.out.println(result.getText());
        softAssert.assertEquals(result.getText(), "You have selected Impressive");

        WebElement noRadio = driver.findElement(By.id("noRadio"));
        softAssert.assertFalse(noRadio.isEnabled());

        softAssert.assertAll();
    }
}