package com.grocery;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BokingEndToEndTest extends BaseTest {

    @Test
    public void completeGroceryOrderFlow() {
        // 1. Search and add Milk (Rs. 55)
        driver.findElement(By.id("searchBox")).sendKeys("Milk");
        driver.findElement(By.xpath("//h3[contains(text(),'Milk')]/following-sibling::button")).click();
        Assert.assertEquals(driver.findElement(By.id("message")).getText().trim(), "Milk added to cart");

        // 2. Clear search and add Rice (Rs. 80) -> Total = 135
        driver.findElement(By.id("searchBox")).clear();
        driver.findElement(By.xpath("//div[@class='product'][.//h3[text()='Rice')]]/button")).click();
        Assert.assertEquals(driver.findElement(By.id("total")).getText().trim(), "135");

        // 3. Checkout
        driver.findElement(By.xpath("//button[text()='Checkout']")).click();

        // 4. Verify confirmation message & cart reset
        String msg = driver.findElement(By.id("message")).getText().trim();
        Assert.assertEquals(msg, "Order Placed Successfully! Total: Rs. 135");
        Assert.assertEquals(driver.findElement(By.id("total")).getText().trim(), "0");
        Assert.assertEquals(driver.findElement(By.id("cartItems")).getText().trim(), "Cart is empty");
    }
}