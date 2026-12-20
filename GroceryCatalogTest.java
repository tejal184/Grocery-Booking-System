package com.grocery;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class GroceryCatalogTest extends BaseTest {

    @Test(priority = 1)
    public void verifyProductCardsCount() {
        List<WebElement> products = driver.findElements(By.cssSelector(".product"));
        System.out.println("Total products: " + products.size());
        Assert.assertEquals(products.size(), 13, "Expected 13 grocery items");
    }

    @Test(priority = 2)
    public void verifyProductNamesAndPrices() {
        List<WebElement> products = driver.findElements(By.cssSelector(".product"));
        for (WebElement p : products) {
            String name = p.findElement(By.tagName("h3")).getText();
            String price = p.findElement(By.tagName("p")).getText();
            System.out.println(name + " -> " + price);
            Assert.assertFalse(name.isEmpty());
            Assert.assertTrue(price.startsWith("Rs. "));
        }
    }

    @Test(priority = 3)
    public void verifySearchFunctionality() {
        WebElement searchBox = driver.findElement(By.id("searchBox"));
        searchBox.sendKeys("Milk");

        List<WebElement> filtered = driver.findElements(By.cssSelector(".product"));
        Assert.assertEquals(filtered.size(), 1);
        Assert.assertEquals(filtered.get(0).findElement(By.tagName("h3")).getText(), "Milk");
    }
}