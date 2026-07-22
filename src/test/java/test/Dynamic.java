package test;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Dynamic extends BaseTest {

    @Test
    public void DynamicProperties() {

        SoftAssert softAssert = new SoftAssert();

        driver.get("https://demoqa.com/dynamic-properties");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement enableButton = driver.findElement(By.id("enableAfter"));
        wait.until(ExpectedConditions.elementToBeClickable(enableButton));
        softAssert.assertTrue(enableButton.isEnabled());

        WebElement colorButton = driver.findElement(By.id("colorChange"));
        wait.until(ExpectedConditions.attributeContains(By.id("colorChange"), "class", "text-danger"));
        softAssert.assertTrue(colorButton.getAttribute("class").contains("text-danger"));

        WebElement visibleButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("visibleAfter")));
        softAssert.assertTrue(visibleButton.isDisplayed());

        softAssert.assertAll();
    }
}