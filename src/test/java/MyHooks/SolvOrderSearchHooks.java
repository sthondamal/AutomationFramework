package MyHooks;


import io.cucumber.java.*;

public class SolvOrderSearchHooks {

    @Before("@Smoke")
    public void setup_Data(){
        System.out.println("setting up the data base");
    }

    /*@Before(order = 2)
    public void setup_browser(){
        System.out.println("Launching the solv appliaction");
    }*/

    @After(order = 1)
    public void teardownDB() {
        System.out.println("teardown the data base application");
    }

    /*@After(order = 2)
    public void teardown() {
        System.out.println("teardown the application");
    }*/

    @BeforeStep("@Sanity")
    public void takeScreenShot(){
        System.out.println("take Screenshot");
    }

    @AfterStep
    public void refreshPage(){
        System.out.println("Refresh your page");
    }

}
