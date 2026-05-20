package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PracticePage {
    WebDriver driver;
    WebElement testLoginPage;

    public PracticePage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getTestLoginPage() {
        return driver.findElement(By.linkText("Test Login Page"));
    }

    public void clickOnLoginButton(){
        getTestLoginPage().click();
    }
}
