package test;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class CheckBox extends BaseTest {

    @Test
    public void SelectCheckboxes() {

        SoftAssert softAssert = new SoftAssert();

        driver.get("https://demoqa.com/checkbox");

        driver.findElement(By.xpath("//span[@title='Home']/preceding-sibling::span[contains(@class,'rc-tree-switcher')]")).click();
        driver.findElement(By.xpath("//span[@title='Desktop']/preceding-sibling::span[contains(@class,'rc-tree-switcher')]")).click();
        driver.findElement(By.xpath("//span[@title='Documents']/preceding-sibling::span[contains(@class,'rc-tree-switcher')]")).click();
        driver.findElement(By.xpath("//span[@title='Downloads']/preceding-sibling::span[contains(@class,'rc-tree-switcher')]")).click();

        driver.findElement(By.xpath("//span[@title='Desktop']/preceding-sibling::span[contains(@class,'rc-tree-checkbox')]")).click();
        driver.findElement(By.xpath("//span[@title='Documents']/preceding-sibling::span[contains(@class,'rc-tree-checkbox')]")).click();
        driver.findElement(By.xpath("//span[@title='Downloads']/preceding-sibling::span[contains(@class,'rc-tree-checkbox')]")).click();

        String selectedItemsText = driver.findElement(By.id("result")).getText();

        softAssert.assertTrue(selectedItemsText.contains("desktop"));
        softAssert.assertTrue(selectedItemsText.contains("documents"));
        softAssert.assertTrue(selectedItemsText.contains("downloads"));

        softAssert.assertAll();
    }
}