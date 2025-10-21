package swaqlap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MyTestCases {

    WebDriver driver = new ChromeDriver();

    @BeforeTest
    public void mySetup() {
        //Open the website
        driver.get("https://www.saucedemo.com/");
        // Maximize the browser window
        driver.manage().window().maximize();
    }

    @Test(priority = 1)
    public void login() {
        // Locate login elements
        WebElement UserNameInputField = driver.findElement(By.id("user-name"));
        WebElement PasswordInputField = driver.findElement(By.id("password"));
        WebElement LoginButton = driver.findElement(By.id("login-button"));

        // Perform login actions
        UserNameInputField.sendKeys("standard_user");
        PasswordInputField.sendKeys("secret_sauce");
        LoginButton.click();
    }

    @Test(priority = 2)
    public void addToCart() {
        // Locate add-to-cart buttons
        WebElement FirstItem = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
        WebElement SecondItem = driver.findElement(By.id("add-to-cart-sauce-labs-fleece-jacket"));

        // Add items to the cart
        FirstItem.click();
        SecondItem.click();
    }

    @Test(priority = 3)
    public void CheckOutProcess() throws InterruptedException {
        // Navigate to the cart page
        driver.navigate().to("https://www.saucedemo.com/cart.html");

        // Click on the Checkout button
        WebElement CheckOutButton = driver.findElement(By.id("checkout"));
        CheckOutButton.click();
        Thread.sleep(2000);

        // Fill out checkout information
        WebElement FirstName = driver.findElement(By.id("first-name"));
        WebElement LastName = driver.findElement(By.id("last-name"));
        WebElement PostalCode = driver.findElement(By.id("postal-code"));
        WebElement ContinueButton = driver.findElement(By.id("continue"));

        FirstName.sendKeys("Tayseer");
        LastName.sendKeys("Alhamad");
        PostalCode.sendKeys("1277");
        ContinueButton.click();
        Thread.sleep(2000);

        // Click on Finish button
        WebElement FinishButton = driver.findElement(By.id("finish"));
        FinishButton.click();
        Thread.sleep(2000);

        // Return to the home/products page
        WebElement BackHomeButton = driver.findElement(By.id("back-to-products"));
        BackHomeButton.click();
    }

    @Test(priority = 4)
    public void RemoveToCart() {
        // Remove items from the cart
        WebElement FirstRemove = driver.findElement(By.id("remove-sauce-labs-backpack"));
        WebElement SecondRemove = driver.findElement(By.id("remove-sauce-labs-fleece-jacket"));

        FirstRemove.click();
        SecondRemove.click();
    }

    @Test(priority = 5)
    public void AddToCartafterRemove() {
        // Add the items again after removing
        WebElement FirstItem = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
        WebElement SecondItem = driver.findElement(By.id("add-to-cart-sauce-labs-fleece-jacket"));

        FirstItem.click();
        SecondItem.click();
    }

    @Test(priority = 6)
    public void logout() throws InterruptedException {
        // Open the burger menu
        WebElement BurgerMenu = driver.findElement(By.id("react-burger-menu-btn"));
        BurgerMenu.click();
        Thread.sleep(2000);

        // Click on Logout
        WebElement LogoutButton = driver.findElement(By.id("logout_sidebar_link"));
        LogoutButton.click();
    }

    @AfterTest
    public void afterTestIsDone() {
        // Close the browser after all tests are done
        driver.close();
        
    }
}

    


