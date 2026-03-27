package com.ihsaan.periplusautomationtest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ShoppingCartTest {
    private WebDriver driver;
    private WebDriverWait wait;

    private static final String EMAIL = "";
    private static final String PASSWORD = "";
    private static final String BASE_URL = "https://www.periplus.com/";
    private static final String SEARCH_PRODUCT_NAME = "Bluey: Oooh, Shiny! A Bluey Flashlight Book Sound Book";

    @BeforeMethod
    public void setupSelenium() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private void waitForPreloaderToDisappear() {
        try {
            WebDriverWait preloaderWait = new WebDriverWait(driver, Duration.ofSeconds(15));
            preloaderWait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("preloader")));
            System.out.println("Preloader disappeared");
        } catch (Exception e) {
            System.out.println("Preloader not found or already hidden");
        }
    }

    @Test
    public void testAddProductToCart() {
        // Open Google Chrome and navigate to Periplus
        driver.get(BASE_URL);
        System.out.println("Navigated to: " + BASE_URL);

        // Step 2: Click Sign In link
        WebElement signInLink = wait.until(
            ExpectedConditions.elementToBeClickable(By.linkText("Sign In"))
        );
        signInLink.click();
        System.out.println("Clicked Sign In link");

        // Step 3: Enter email
        WebElement emailField = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.name("email"))
        );
        emailField.clear();
        emailField.sendKeys(EMAIL);
        System.out.println("Entered email: " + EMAIL);

        // Step 4: Enter password
        WebElement passwordField = driver.findElement(By.name("password"));
        passwordField.clear();
        passwordField.sendKeys(PASSWORD);
        System.out.println("Entered password");

        // Step 5: Click Login button
        WebElement loginButton = driver.findElement(By.id("button-login"));
        loginButton.click();
        System.out.println("Clicked Login button");

        // Wait for login to complete - redirect to account page
        wait.until(ExpectedConditions.urlContains("account/Your-Account"));
        System.out.println("Login successful - Redirected to: " + driver.getCurrentUrl());

        // Step 6: Search for a specific product
        WebElement searchBox = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.id("filter_name_desktop"))
        );
        searchBox.clear();
        searchBox.sendKeys(SEARCH_PRODUCT_NAME);
        searchBox.submit();
        System.out.println("Searching for: " + SEARCH_PRODUCT_NAME);

        // Wait for product grid to load first
        wait.until(ExpectedConditions.presenceOfElementLocated(By.className("row-category-grid")));

        // Wait for page to fully render
        waitForPreloaderToDisappear();

        // Step 7: Click on specific product by name
        WebElement specificProduct = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class, 'row-category-grid')]//a[contains(text(), 'Bluey:')]")
            )
        );
        specificProduct.click();
        System.out.println("Clicked on product: Bluey:");

        // Wait for preloader to disappear after navigate to another page
        waitForPreloaderToDisappear();

        // Step 8: Add product to cart 
        WebElement addToCartButton = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector("button.btn-add-to-cart"))
        );
        
        addToCartButton.click();
        System.out.println("Clicked Add to Cart button");

        // Step 8.5: Close success popup
        WebElement closeSuccessAddToCartPopUp = wait.until(
            ExpectedConditions.elementToBeClickable(By.cssSelector("button.btn-modal-close"))
        );
        
        closeSuccessAddToCartPopUp.click();
        System.out.println("Clicked Success Added to Cart Popup button");

        // Step 9: Verify product has been successfully added to cart
        WebElement cartIcon = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("show-your-cart"))
        );
        cartIcon.click();

        System.out.println("Clicked cart icon");

        
        // Step 10: Verify the specific product is in cart
        boolean isProductInCart = driver.findElements(
            By.xpath("//div[contains(@class, 'cart')]//a[contains(text(), '" + SEARCH_PRODUCT_NAME + "')]")
        ).size() > 0;

        Assert.assertTrue(isProductInCart, "Product '" + SEARCH_PRODUCT_NAME + "' should be in the cart");

        System.out.println("Verified: Product '" + SEARCH_PRODUCT_NAME + "' is in the cart");
        System.out.println("TEST PASSED: Product successfully added to cart");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed");
        }
    }
}
