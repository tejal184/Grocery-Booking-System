package com.grocery;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartQuantityTest extends BaseTest {

    @Test(priority = 1)
    public void addItemAndIncreaseDecreaseQuantity() {
       
        WebElement tomatoCard = driver.findElement(
                By.xpath("//div[@class='product'][.//h3[text()='Tomato']]")
        );
        tomatoCard.findElement(By.tagName("button")).click();
        Assert.assertEquals(driver.findElement(By.id("total")).getText().trim(), "30");

        // Increase quantity using '+'
        driver.findElement(By.xpath("//div[@id='cartItems']//button[text()='+']")).click();
        Assert.assertEquals(driver.findElement(By.id("total")).getText().trim(), "60");

        // Decrease quantity using '-'
        driver.findElement(By.xpath("//div[@id='cartItems']//button[normalize-space()='-']")).click();
        Assert.assertEquals(driver.findElement(By.id("total")).getText().trim(), "30");
    }
}