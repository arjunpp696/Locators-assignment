package test;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Tables extends BaseTest {

    @Test
    public void RecordAndSearch() {

        SoftAssert softAssert = new SoftAssert();

        driver.get("https://demoqa.com/webtables");

        driver.findElement(By.id("addNewRecordButton")).click();

        driver.findElement(By.id("firstName")).sendKeys("Arjun");
        driver.findElement(By.id("lastName")).sendKeys("Premlal");
        driver.findElement(By.id("userEmail")).sendKeys("arjun@gmail.com");
        driver.findElement(By.id("age")).sendKeys("26");
        driver.findElement(By.id("salary")).sendKeys("5000");
        driver.findElement(By.id("department")).sendKeys("QA");

        driver.findElement(By.id("submit")).click();

        driver.findElement(By.id("searchBox")).sendKeys("Arjun");

        String tableText = driver.findElement(By.xpath("//tbody")).getText();

        softAssert.assertTrue(tableText.contains("Arjun"));
        softAssert.assertTrue(tableText.contains("Premlal"));
        softAssert.assertTrue(tableText.contains("arjun@gmail.com"));
        softAssert.assertTrue(tableText.contains("26"));
        softAssert.assertTrue(tableText.contains("5000"));
        softAssert.assertTrue(tableText.contains("QA"));

        softAssert.assertAll();
    }
}