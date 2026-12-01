package stepdefs;

import io.cucumber.java.en.*;
import base.BaseClass;
import pages.LoginPage;

public class LoginSteps extends BaseClass {
    LoginPage lp;

    @Given("user launches application")
    public void launch() {
        setup();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        lp = new LoginPage(driver);
    }

    @When("user enters username and password")
    public void login() {
        lp.login("Admin", "admin123");
    }

    @Then("user should login successfully")
    public void verify() {
        tearDown();
    }
}