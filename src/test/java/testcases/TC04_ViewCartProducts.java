package testcases;


import org.testng.annotations.Test;
import pages.P01_LoginPage;
import pages.P02_InventoryPage;

import static drivers.DriverHolder.getDriver;
import static util.Utility.getRandomIntFrom1To6;

public class TC04_ViewCartProducts extends TestBase{


    String username = "standard_user";
    String password = "secret_sauce";

    static int numberOfProducts=getRandomIntFrom1To6();

    @Test(priority = 1,description = "View Cart Products")
    public void ViewCartProducts_P() throws InterruptedException {

        // login
        new P01_LoginPage(getDriver()).fillUsername(username).fillPassword(password).clickLoginButton();
        // select random products
        System.out.println(numberOfProducts);
        new P02_InventoryPage(getDriver()).selectRandomProducts(numberOfProducts).viewCartProducts();
    }

}
