package com.grocery;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class BookingValidationTest extends BaseTest {

    @DataProvider(name = "searchQueries")
    public Object[][] searchQueries() {
        return new Object[][]{
                {"Apple", 1},
                {"Rice", 1},
                {"xyz123", 1}
        };
    }

    @Test(dataProvider = "searchQueries", priority = 1)
    public void searchValidation(String query, int expectedCount) {
        driver.findElement(By.id("searchBox")).clear();
        driver.findElement(By.id("searchBox")).sendKeys(query);

        int actualCount = driver.findElements(By.cssSelector(".product")).size();
        Assert.assertEquals(actualCount, expectedCount);

        if (expectedCount == 0) {
            Assert.assertTrue(driver.findElement(By.id("products")).getText().contains("No products found"));
        }
    }

    @Test(priority = 2)
    public void checkoutWithEmptyCartValidation() {
        driver.findElement(By.xpath("//button[text()='Checkout']")).click();
        Assert.assertEquals(driver.findElement(By.id("message")).getText().trim(), "Your Cart is Empty!");
    }
}