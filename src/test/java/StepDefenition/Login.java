package StepDefenition;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Login {

    @Given("a registered User Exists")
    public void a_registered_user_exists() {
        System.out.println("a registered User Exists");
    }
    @And("User is on Seller Portal Login page")
    public void user_is_on_seller_portal_login_page() {
        System.out.println("User is on Seller Portal Login page");
    }

    @Then("seller clicks on Login button")
    public void seller_clicks_on_login_button() {
        System.out.println("seller clicks on Login button");
    }

    @When("seller enter the User Name {string} and {string}")
    public void sellerEnterTheUserNameAnd(String arg0, String arg1) {
        System.out.println("Seller Enters Username :" +arg0 +" Password :"+arg1 );
    }
}
