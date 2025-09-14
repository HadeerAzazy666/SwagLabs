package testcases;


import org.testng.annotations.Test;
import pages.P01_LoginPage;

import static drivers.DriverHolder.getDriver;

public class TC01_Login extends TestBase {

    String username="standard_user";
    String password="secret_sauce";


    @Test(priority = 1,description = "Login to SWAGLABS web app using valid data")
    public void validateLoginWithValidData_P(){
        new P01_LoginPage(getDriver()).fillUsername(username).fillPassword(password).clickLoginButton();
    }

    @Test(priority = 2,description = "Login to SWAGLABS using invalid username")
    public void checkLoginWithInvalidUsername_N(){

        username="Testtest";
        new P01_LoginPage(getDriver()).fillUsername(username).fillPassword(password).clickLoginButton();

    }
    @Test(priority = 3,description = "Login to SWAGLABS using invalid password")
    public void checkLoginWithInvalidPassword_N(){

        password="password@123";
        username="standard_user";
        new P01_LoginPage(getDriver()).fillUsername(username).fillPassword(password).clickLoginButton();

    }

    @Test(priority = 4,description = "Login to SWAGLABS using invalid username and password")
    public void checkLoginWithInvalidUsernameAndPassword_N(){

        password="password@123";
        username="testtest";
        new P01_LoginPage(getDriver()).fillUsername(username).fillPassword(password).clickLoginButton();

    }




}
