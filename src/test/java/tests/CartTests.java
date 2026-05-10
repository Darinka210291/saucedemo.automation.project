package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTests extends BaseTest {

    // Тест 1: Додавање на еден производ во кошничка (Smoke)
    @Test(groups = {"smoke"})
    public void testAddSingleItemToCart() {
        login("standard_user", "secret_sauce");

        // Го додаваме првиот производ (Sauce Labs Backpack) во кошничка
        addToCart("add-to-cart-sauce-labs-backpack");

        // Проверуваме дали бројката на кошничката стана "1"
        WebElement cartBadge = driver.findElement(By.className("shopping_cart_badge"));
        Assert.assertEquals(cartBadge.getText(), "1", "Бројот на артикли во кошничката не е точен!");
    }

    // Тест 2: Додавање на повеќе производи (Regression)
    @Test(groups = {"regression"})
    public void testAddMultipleItemsToCart() {
        login("standard_user", "secret_sauce");

        // Додаваме два производи
        addToCart("add-to-cart-sauce-labs-backpack");
        addToCart("add-to-cart-sauce-labs-bolt-t-shirt");

        // Проверуваме дали бројката на кошничката сега е "2"
        WebElement cartBadge = driver.findElement(By.className("shopping_cart_badge"));
        Assert.assertEquals(cartBadge.getText(), "2", "Бројот на артикли не се зголеми на 2!");
    }

    // Тест 3: Отстранување на производ од кошничка (Regression)
    @Test(groups = {"regression"})
    public void testRemoveItemFromCart() {
        login("standard_user", "secret_sauce");

        // Прво додаваме производ
        addToCart("add-to-cart-sauce-labs-backpack");

        // Го наоѓаме копчето "Remove" и кликаме на него
        WebElement removeButton = driver.findElement(By.id("remove-sauce-labs-backpack"));
        removeButton.click();

        // Проверуваме дали бројката (значката) на кошничката исчезна (ја нема на екранот)
        boolean isBadgePresent = driver.findElements(By.className("shopping_cart_badge")).size() > 0;
        Assert.assertFalse(isBadgePresent, "Кошничката требаше да биде празна, но сè уште има значка!");
    }
}



