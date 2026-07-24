package test;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Tables extends BaseTest {

    @Test
    public void Search() {
        SoftAssert softAssert = new SoftAssert();
        ReadConfig config = new ReadConfig();

        driver.get(config.getUrl() + "webtables");

        driver.findElement(By.id("addNewRecordButton")).click();
        driver.findElement(By.id("firstName")).sendKeys(config.getFirstName());
        driver.findElement(By.cssSelector("input[placeholder='Last Name']")).sendKeys(config.getLastName());
        driver.findElement(By.xpath("//input[@placeholder='name@example.com']")).sendKeys(config.getTableEmail());
        driver.findElement(By.id("age")).sendKeys(config.getAge());
        driver.findElement(By.id("salary")).sendKeys(config.getSalary());
        driver.findElement(By.id("department")).sendKeys(config.getDepartment());
        driver.findElement(By.id("submit")).click();

        driver.findElement(By.id("searchBox")).sendKeys(config.getFirstName());


        String tableText = driver.findElement(By.tagName("tbody")).getText();

        softAssert.assertTrue(tableText.contains(config.getFirstName()));
        softAssert.assertTrue(tableText.contains(config.getLastName()));
        softAssert.assertTrue(tableText.contains(config.getTableEmail()));
        softAssert.assertTrue(tableText.contains(config.getAge()));
        softAssert.assertTrue(tableText.contains(config.getSalary()));
        softAssert.assertTrue(tableText.contains(config.getDepartment()));
        softAssert.assertAll();
    }
}