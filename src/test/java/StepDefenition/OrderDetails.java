package StepDefenition;

import io.cucumber.java.en.*;


public class OrderDetails {

    @Given("a registered Seller Exists")
    public void a_registered_seller_exists() {
        System.out.println("a registered Seller Exists");
    }
    @Given("seller is on Seller Portal Login page")
    public void seller_is_on_seller_portal_login_page() {
        System.out.println("seller is on Seller Portal Login page");
    }
    @When("seller enter the mobile number {long}")
    public void seller_enter_the_mobile_number(long mobile) {
        System.out.println("seller enter the mobile number");
    }
    @When("seller enters the otp {int}")
    public void seller_enters_the_otp(Integer OTP) {
        System.out.println("seller enters the otp ");
    }
    @When("seller clicks on Proceed button")
    public void seller_clicks_on_proceed_button() {
        System.out.println("seller enters the otp ");
    }
    @Then("Seller clicks on All Orders")
    public void seller_clicks_on_all_orders() {
        System.out.println("seller enters the otp");
    }
    @Then("Seller checks the Retail or bulk order")
    public void seller_checks_the_retail_or_bulk_order() {
        System.out.println("Seller checks the Retail or bulk order");
    }
    @Then("Seller checks the Delivered order")
    public void seller_checks_the_delivered_order() {
        System.out.println("Seller checks the Delivered order");
    }
    @Then("Seller checks the Returned order")
    public void seller_checks_the_returned_order() {
        System.out.println("Seller checks the Returned order");
    }
    @Then("Seller checks the FTL order")
    public void seller_checks_the_ftl_order() {
        System.out.println("Seller checks the FTL order");

    }
    }

