package Test;

import Base.Base;
import Page.Page;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestLogin extends Base {

    @Test
    public void testLoginSuccess() {
        Page loginPage = new Page(driver);
        loginPage.login("neltest", "neltest");

        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "Login should be successful but failed!");
    }

    @Test
    public void testLoginFailure() {
        Page loginPage = new Page(driver);
        loginPage.login("invalidUser", "invalidPass");

        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(actualError.contains("The username and password could not be verified"),
                "Expected error message not shown!");
    }
}
