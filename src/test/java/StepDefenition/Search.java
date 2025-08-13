package StepDefenition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.sl.In;

public class Search {

    @Given("user is logged into the application")
    public void user_is_logged_into_the_application (){
        System.out.println("user is logged into the application");
    }

    @When("navigate to search bar and search for a product name {string} and price {int}")
    public void navigate_to_search_bar_and_search_for_a_product_name_and_price(String productName, Integer productPrice){
        System.out.println("navigate to search bar  and search for a product name " + productName + "and price: " +productPrice);
    }

    @Then("the results for the searched product {string} is displayed")
    public void search_Results(String productName){
        System.out.println("results for the searched product " +productName + " is displayed");
    }


}
