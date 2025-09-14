package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class P01_LoginPage extends PageBase{

    //Step 1: constructor to initialize webdriver
    public P01_LoginPage(WebDriver driver) {
        super(driver);
    }

    // Step 2: Define locators using By

    private final By username= By.id("user-name");
    private final By password= By.id("password");
    private final By loginButton= By.id("login-button");


    // public action methods

    public P01_LoginPage fillUsername(String username){
        driver.findElement(this.username).sendKeys(username);
        return this;
    }
    public P01_LoginPage fillPassword(String password){
        driver.findElement(this.password).sendKeys(password);
        return this;
    }

    public P01_LoginPage clickLoginButton(){
        driver.findElement(this.loginButton).click();
        return this;
    }

}
