package base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    public WebDriver driver; //

    @BeforeMethod(alwaysRun = true)//
    public void setup() {
        driver = new ChromeDriver(); //
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); //
        driver.get("https://www.saucedemo.com"); //
    }

    @AfterMethod(alwaysRun = true) //
    public void teardown() {
        if (driver != null) {
            driver.quit(); //
        }
    }

    // Helper метод за најава
    public void login(String username, String password) {
        WebElement usernameField = driver.findElement(By.id("user-name"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));

        usernameField.clear();
        usernameField.sendKeys(username);
        passwordField.clear();
        passwordField.sendKeys(password);
        loginButton.click();
    }

    // Helper метод за додавање во кошничка
    public void addToCart(String addToCartButtonId) {
        WebElement addButton = driver.findElement(By.id(addToCartButtonId));
        addButton.click();
    }
}

