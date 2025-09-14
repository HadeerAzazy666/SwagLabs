package testcases;

import org.testng.annotations.Test;
import pages.P01_LoginPage;
import pages.P02_InventoryPage;

import static drivers.DriverHolder.getDriver;

public class TC05_SortingTheProducts extends TestBase{

    String username="standard_user";
    String password="secret_sauce";


    @Test(priority = 1,description = "Login then Sort the products")
    public void sortingTheProducts_P() throws InterruptedException {

//      loginPage.login(username,password);
//      loginPage.fillUsername(username).fillPassword(password).clickLoginButton();
        new P01_LoginPage(getDriver()).fillUsername(username).fillPassword(password).clickLoginButton();
        Thread.sleep(3000);
        new P02_InventoryPage(getDriver()).sortProducts("az");

    }


}
