package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class P04_CheckoutPage extends PageBase{
    public P04_CheckoutPage(WebDriver driver) {
        super(driver);
    }

    //Locator
    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By zipCodeField = By.id("postal-code");
    private final By continueButton = By.className("cart_button");
    private final By finishButton = By.className("cart_button");
    private final By successfulOrderMsg = By.className("complete-header");



    //method

    public P04_CheckoutPage fillFirstNameField(String firstName){
        driver.findElement(this.firstNameField).sendKeys(firstName);
        return this;
    }
    public P04_CheckoutPage fillLastNameField(String lastName) {
        driver.findElement(this.lastNameField).sendKeys(lastName);
        return this;
    }
    public P04_CheckoutPage fillZipCodeField(String zipCode) {
        driver.findElement(this.zipCodeField).sendKeys(zipCode);
        return this;
    }

    public void clickContinueButton(){
        driver.findElement(this.continueButton).click();
    }

    public void clickFinishButton(){
        driver.findElement(finishButton).click();
    }

    public String getSuccessfulOrderMsg(){
        return driver.findElement(successfulOrderMsg).getText();
    }


}
