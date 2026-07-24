package test;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TextBox extends BaseTest {

    @Test
    public void textBox () {
        ReadConfig config = new ReadConfig();
       driver.get(config.getUrl() + "text-box");
        driver.findElement(By.id("userName")).sendKeys(config.getName());
        driver.findElement(By.xpath("//input[contains(@id,'Email')]")).sendKeys(config.getEmail());
        driver.findElement(By.xpath("//textarea[@placeholder='Current Address']")).sendKeys(config.getCurrentAddress());
        driver.findElement(By.xpath("//textarea[contains(@id,'permanent')]")).sendKeys(config.getPermanentAddress());

        driver.findElement(By.id("submit")).click();


        String name = driver.findElement(By.xpath("//div[@id='output']//p[@id='name']")).getText();
        String email = driver.findElement(By.xpath("//div[@id='output']//p[@id='email']")).getText();
        String currentAddress = driver.findElement(By.xpath("//div[@id='output']//p[@id='currentAddress']")).getText();
        String permanentAddress = driver.findElement(By.xpath("//div[@id='output']//p[@id='permanentAddress']")).getText();

        System.out.println(name);
        System.out.println(email);
        System.out.println(currentAddress);
        System.out.println(permanentAddress);

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(name, "Name:" + config.getName());
        softAssert.assertEquals(email, "Email:" + config.getEmail());
        softAssert.assertEquals(currentAddress, "Current Address :" + config.getCurrentAddress());
        softAssert.assertEquals(permanentAddress, "Permananet Address :" + config.getPermanentAddress());
        softAssert.assertAll();
    }
}