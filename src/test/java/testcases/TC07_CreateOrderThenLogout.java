package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.P01_LoginPage;
import pages.P02_InventoryPage;
import pages.P03_CartPage;
import pages.P04_CheckoutPage;

import static drivers.DriverHolder.getDriver;
import static util.Utility.*;

public class TC07_CreateOrderThenLogout extends TestBase{

    String username = "standard_user";
    String password = "secret_sauce";
    String actualMsg = "THANK YOU FOR YOUR ORDER";
    String firstName = generateRandomName();
    String lastName = generateRandomName();
    String zipCode = generateRandomZipCode();

    static int numberOfProducts = getRandomIntFrom1To6();

    @Test(priority = 1, description = "Create Successful Order then Logout")
    public void createOrderThenLogout_P() throws InterruptedException {

        // login
        new P01_LoginPage(getDriver()).fillUsername(username).fillPassword(password).clickLoginButton();
        // select random products
        System.out.println(numberOfProducts);
        new P02_InventoryPage(getDriver()).selectRandomProducts(numberOfProducts);

        new P02_InventoryPage(getDriver()).clickCartButton();
        Thread.sleep(2000);

        new P03_CartPage(getDriver()).clickCheckOutButton();
        Thread.sleep(2000);

        new P04_CheckoutPage(getDriver()).fillFirstNameField(firstName).fillLastNameField(lastName).fillZipCodeField(zipCode).clickContinueButton();
        Thread.sleep(3000);

        new P04_CheckoutPage(getDriver()).clickFinishButton();
        Thread.sleep(3000);

        //3rd Assertion for successful order msg
//        Assert.assertEquals(actualMsg,P04_CheckoutPage.getSuccessfulOrderMsg(),"Order Not Completed");

    }
}
