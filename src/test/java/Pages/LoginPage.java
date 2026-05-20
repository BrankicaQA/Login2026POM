package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    WebDriver driver;
    WebElement logoutButton;
    WebElement loggedInMessage;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getLogoutButton() {
        return driver.findElement(By.className("wp-block-group"));
    }

    public WebElement getLoggedInMessage() {
        return driver.findElement(By.className("has-text-align-center"));
    }

    public void clickOnLogoutButton(){
        getLogoutButton().click();
    }
}
