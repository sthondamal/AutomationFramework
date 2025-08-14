package StepDefenition;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

public class UserRegistration {

    @Given("User is on the registration page")
    public void user_is_on_the_registration_page() {
        System.out.println("User is on the registration page");

    }
    @When("user enters the following details")
    public void user_enters_the_following_details(DataTable table) {
      List<List<String>> userList = table.asLists(String.class);

      for(List<String> e : userList){
          System.out.println(e);
      }
    }

    @When("user enters the following details with different Maps")
    public void user_enters_the_following_details_with_different_maps(DataTable mapTable) {
        List<Map<String,String>> userMList = mapTable.asMaps(String.class,String.class);

        //System.out.print(userMList);
        for(Map<String,String> e : userMList){
            System.out.println(e.get("F Name"));
            System.out.println(e.get("L Name"));
            System.out.println(e.get("email"));
            System.out.println(e.get("pwd"));
            System.out.println(e.get("place"));
        }
    }

    @Then("User Registration completes")
    public void user_registration_completes() {
        System.out.println("User Registration completes");
    }
}