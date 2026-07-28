package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.List;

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
        WebElement lastRow = driver.findElement(By.xpath("//tbody/tr[last()]"));

        List<WebElement> cells = lastRow.findElements(By.tagName("td"));
        System.out.println(cells.get(0).getText());

        softAssert.assertEquals(cells.get(0).getText(), config.getFirstName());
        softAssert.assertEquals(cells.get(1).getText(), config.getLastName());
        softAssert.assertEquals(cells.get(2).getText(), config.getAge());
        softAssert.assertEquals(cells.get(3).getText(), config.getTableEmail());
        softAssert.assertEquals(cells.get(4).getText(), config.getSalary());
        softAssert.assertEquals(cells.get(5).getText(), config.getDepartment());

        softAssert.assertAll();;

        softAssert.assertAll();
    }
}