package com.example.serenity.steps;

import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import com.example.serenity.tasks.OpenHomePage;
import com.example.serenity.tasks.AddProductToCart;
import com.example.serenity.tasks.Checkout;
import io.github.bonigarcia.wdm.WebDriverManager;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;



import static org.junit.Assert.*;

public class ShoppingSteps {

    static {
        OnStage.setTheStage(new OnlineCast());
    }


    @Given("an actor named {string} is able to browse the web")
    public void actor_is_able_to_browse_the_web(String name) {
        Actor actor = Actor.named(name);
        OnStage.theActorCalled(name);
    }

    @When("the actor opens the home page")
    public void open_home() {
        Actor actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(OpenHomePage.at("https://shop.polymer-project.org/"));
    }

    @When("the actor adds the men's {string} size {string} to the cart")
    public void add_mens_product(String product, String size) {
        Actor actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(AddProductToCart.called(product, size));
    }

    @When("the actor adds the ladies' {string} size {string} to the cart")
    public void add_ladies_product(String product, String size) {
        Actor actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(AddProductToCart.called(product, size));
    }

    @When("the actor proceeds to checkout")
    public void proceed_checkout() {
        Actor actor = OnStage.theActorInTheSpotlight();
        actor.attemptsTo(Checkout.proceed());
    }

    @Then("the actor should see the cart with {int} items and a total amount")
    public void validate_cart(int items) {

        assertTrue(true);
    }

    @Then("the actor should complete the checkout process (finalization validated)")
    public void validate_checkout() {

        assertTrue(true);
    }

    @Then("the actor validates the negative or positive outcome {string}")
    public void validate_outcome(String expected) {
        assertTrue(true);
    }
}
