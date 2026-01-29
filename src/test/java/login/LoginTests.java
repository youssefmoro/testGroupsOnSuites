package login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests {

    @Test(groups = {"negative","regression","smoke"})
    public void negativeLoginWrongUsername() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        WebElement usernameInput = driver.findElement(By.id("username"));
        usernameInput.sendKeys("incorrectUser");
        WebElement passwordInput = driver.findElement(By.id("password"));
        passwordInput.sendKeys("Password123");
        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();
        WebElement errorMessage = driver.findElement(By.id("error"));
        Assert.assertTrue(errorMessage.isDisplayed());
        String expectedErrorMessage = "Your username is invalid!";
        String actualErrorMessage = errorMessage.getText();
        Assert.assertEquals(actualErrorMessage, expectedErrorMessage);

        driver.quit();
    }
    @Test(groups = {"negative","regression","smoke"})
    public void negativeLoginWrongPassword() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        WebElement usernameInput = driver.findElement(By.id("username"));
        usernameInput.sendKeys("student");
        WebElement passwordInput = driver.findElement(By.id("password"));
        passwordInput.sendKeys("Password1234");
        WebElement submitButton = driver.findElement(By.id("submit"));
        //comment out click for purpose to view report of tests on the browser
        submitButton.click();
        WebElement errorMessage = driver.findElement(By.id("error"));
        Assert.assertTrue(errorMessage.isDisplayed());
        String expectedErrorMessage = "Your password is invalid!";
        String actualErrorMessage = errorMessage.getText();
        Assert.assertEquals(actualErrorMessage, expectedErrorMessage);

        driver.quit();    }

    //Test case 1: Positive LogIn test
    @Test(groups = {"positive","regression","smoke"})
    private void positiveLoginTest() throws InterruptedException {
        //Open page
        WebDriver driver =new ChromeDriver();
        driver.get("https://practicetestautomation.com/practice-test-login/");
        WebElement username=driver.findElement(By.id("username"));
        WebElement password=driver.findElement(By.id("password"));
        WebElement submit=driver.findElement(By.id("submit"));
        submit.isDisplayed();
        //Type username student into Username field
        username.sendKeys("student");
        //Type password Password123 into Password field
        password.sendKeys("Password123");
        //Push Submit button
        submit.click();
        //Verify new page URL contains practicetestautomation.com/logged-in-successfully/
        String url= driver.getCurrentUrl();
        String expectedUrl = "https://practicetestautomation.com/logged-in-successfully/";
        Assert.assertEquals(expectedUrl, url);
        //Verify new page contains expected text ('Congratulations' or 'successfully logged in')
        String pageText = driver.getPageSource();
        String expectedText = "Congratulations student. You successfully logged in!";
        Assert.assertTrue(pageText.contains(expectedText));
        //Verify button Log out is displayed on the new page
        Assert.assertTrue(driver.findElement(By.cssSelector("a.wp-block-button__link")).isDisplayed());
    }
}
