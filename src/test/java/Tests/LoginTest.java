package Tests;

import Base.BaseTest;
import Pages.HomePage;
import Pages.LoginPage;
import Pages.PracticePage;
import Pages.TestLogin;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {

    String validUserName= "student";
    String validPassword = "Password123";
    String invalidUserName= "non student";
    String invalidPassword = "Password";

    @BeforeMethod
    public void pageSetup(){
    driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    driver.navigate().to("https://practicetestautomation.com/");

    homePage = new HomePage(driver);
    practicePage= new PracticePage(driver);
    testLogin = new TestLogin(driver);
    loginPage = new LoginPage(driver);


    }
@Test(priority = 1)
    public void validLoginTest(){
      homePage.clickPracticeButton();
      practicePage.clickOnLoginButton();
      testLogin.inputValidUsername(validUserName);
      testLogin.inputValidPassword(validPassword);
      testLogin.clickOnSubmitButton();
    Assert.assertTrue(loginPage.getLogoutButton().isDisplayed());
    Assert.assertTrue(loginPage.getLoggedInMessage().getText().contains("student"));
}
@Test(priority = 2)
    public void invalidLoginTestUsername(){
    homePage.clickPracticeButton();
    practicePage.clickOnLoginButton();
    testLogin.inputValidUsername(invalidUserName);
    testLogin.inputValidPassword(validPassword);
    testLogin.clickOnSubmitButton();
    Assert.assertTrue(testLogin.getError().isDisplayed());


}
    @Test(priority = 3)
    public void invalidLoginTestPassword(){
        homePage.clickPracticeButton();
        practicePage.clickOnLoginButton();
        testLogin.inputValidUsername(validUserName);
        testLogin.inputValidPassword(invalidPassword);
        testLogin.clickOnSubmitButton();
        Assert.assertTrue(testLogin.getError().isDisplayed());

    }

    @Test(priority = 4)
    public void testLogout(){
        homePage.clickPracticeButton();
        practicePage.clickOnLoginButton();
        testLogin.inputValidUsername(validUserName);
        testLogin.inputValidPassword(validPassword);
        testLogin.clickOnSubmitButton();
        loginPage.clickOnLogoutButton();
        String expectedUrl= "https://practicetestautomation.com/practice-test-login/";
        Assert.assertEquals(driver.getCurrentUrl(), expectedUrl);
    }

    @AfterMethod
    public void quit(){
        driver.quit();

    }




}
