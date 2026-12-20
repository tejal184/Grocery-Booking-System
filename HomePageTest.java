package com.grocery;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test(priority = 1)
    public void verifyTitle() {
        String title = driver.getTitle();
        System.out.println("Page title: " + title);
        Assert.assertTrue(title.contains("FreshKart Grocery"), "Incorrect page title");
    }

    @Test(priority = 2)
    public void verifyHeading() {
        String heading = driver.findElement(By.tagName("h1")).getText();
        Assert.assertTrue(heading.contains("FreshKart Grocery"), "Heading not displayed");
    }

    @Test(priority = 3)
    public void verifySearchAndProductsSection() {
        Assert.assertTrue(driver.findElement(By.id("searchBox")).isDisplayed(), "Search box missing");
        Assert.assertTrue(driver.findElement(By.id("products")).isDisplayed(), "Products section missing");
    }

    @Test(priority = 4)
    public void verifyCartSection() {
        Assert.assertEquals(driver.findElement(By.id("cartItems")).getText().trim(), "Cart is empty");
        Assert.assertEquals(driver.findElement(By.id("total")).getText().trim(), "0");
    }
}