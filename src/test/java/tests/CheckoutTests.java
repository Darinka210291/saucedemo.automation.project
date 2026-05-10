package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTests extends BaseTest {

    // Тест 1: Комплетно и успешно купување (Smoke)
    @Test(groups = {"smoke"})
    public void testSuccessfulCheckout() {
        login("standard_user", "secret_sauce");

        // 1. Додај производ во кошничка и оди во кошничката
        addToCart("add-to-cart-sauce-labs-backpack");
        driver.findElement(By.className("shopping_cart_link")).click();

        // 2. Кликни на копчето "Checkout"
        driver.findElement(By.id("checkout")).click();

        // 3. Пополни ги личните податоци
        driver.findElement(By.id("first-name")).sendKeys("Darinka");
        driver.findElement(By.id("last-name")).sendKeys("Dimiskovska");
        driver.findElement(By.id("postal-code")).sendKeys("1050");
        driver.findElement(By.id("continue")).click();

        // 4. Заврши ја нарачката
        driver.findElement(By.id("finish")).click();

        // 5. Провери дали се појави пораката "Thank you for your order!"
        WebElement header = driver.findElement(By.className("complete-header"));
        Assert.assertEquals(header.getText(), "Thank you for your order!", "Нарачката не беше успешна!");
    }

    // Тест 2: Проверка на грешка при празни полиња за Checkout (Regression)
    @Test(groups = {"regression"})
    public void testCheckoutWithEmptyForm() {
        login("standard_user", "secret_sauce");

        // Оди директно во кошничката и започни Checkout
        driver.findElement(By.className("shopping_cart_link")).click();
        driver.findElement(By.id("checkout")).click();

        // Кликни на "Continue" без да пополниш ништо
        driver.findElement(By.id("continue")).click();

        // Провери дали се појавува порака за грешка за името
        WebElement errorMessage = driver.findElement(By.cssSelector("h3[data-test='error']"));
        Assert.assertTrue(errorMessage.getText().contains("Error: First Name is required"),
                "Не се појави точната грешка за празно име!");
    }
}