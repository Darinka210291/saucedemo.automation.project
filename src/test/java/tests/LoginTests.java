package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTests extends BaseTest {

    @Test(groups = {"smoke"}) //
    public void testValidLogin() {
        login("standard_user", "secret_sauce"); //
        Assert.assertEquals(driver.getTitle(), "Swag Labs", "Насловот не се совпаѓа!"); //
    }

    @Test(groups = {"regression"}) //
    public void testInvalidLogin() {
        login("invalid_user", "wrong_password"); //
        WebElement errorMessage = driver.findElement(By.cssSelector("h3[data-test='error']"));
        Assert.assertTrue(errorMessage.isDisplayed(), "Грешката не е видлива!"); //
    }

    @Test(groups = {"regression"}) //
    public void testLockedUser() {
        login("locked_out_user", "secret_sauce"); //
        WebElement errorMessage = driver.findElement(By.cssSelector("h3[data-test='error']"));
        String errorText = errorMessage.getText();
        Assert.assertTrue(errorText.contains("Sorry, this user has been locked out."),
                "Пораката не содржи текст за блокиран корисник!"); //
    }
}


