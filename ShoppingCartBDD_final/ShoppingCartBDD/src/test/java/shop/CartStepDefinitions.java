package shop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Task 1 - Step definitions for the basic Shopping Cart scenarios.
 *
 * State is held in the shared {@link World} (injected by picocontainer); the
 * hooks that create/clean the cart live in {@link Hooks}. These steps are
 * deliberately thin - all business rules live in {@link Cart}.
 *
 * Cucumber Expressions used: {int}, {string} and {double}.
 */
public class CartStepDefinitions {

    private final World world;

    public CartStepDefinitions(World world) {
        this.world = world;
    }

    @Given("the cart is empty")
    public void theCartIsEmpty() {
        world.cart.clear();
    }

    @Given("the cart contains {int} {string}")
    public void theCartContains(int quantity, String item) {
        world.cart.addItem(item, quantity);
    }

    @When("the customer adds {int} {string}")
    public void theCustomerAdds(int quantity, String item) {
        try {
            world.cart.addItem(item, quantity);
        } catch (IllegalArgumentException e) {
            world.errorMessage = e.getMessage();
            world.lastException = e;
        }
    }

    @When("the customer removes {string}")
    public void theCustomerRemoves(String item) {
        try {
            world.cart.removeItem(item);
        } catch (IllegalArgumentException e) {
            world.errorMessage = e.getMessage();
            world.lastException = e;
        }
    }

    @Then("the cart should contain {int} {string}")
    public void theCartShouldContain(int quantity, String item) {
        assertEquals(quantity, world.cart.getQuantity(item));
    }

    @Then("the cart should not contain {string}")
    public void theCartShouldNotContain(String item) {
        assertFalse(world.cart.containsItem(item));
    }

    @Then("the cart total should be ${int}")
    public void theCartTotalShouldBe(int expectedTotal) {
        assertEquals(expectedTotal, world.cart.getTotal(), 0.01);
    }

    @Then("the cart subtotal should be ${int}")
    public void theCartSubtotalShouldBe(int expectedSubtotal) {
        assertEquals(expectedSubtotal, world.cart.getSubtotal(), 0.01);
    }

    // Uses the {double} Cucumber Expression (Task 1C requirement).
    @Then("the cart subtotal should equal {double}")
    public void theCartSubtotalShouldEqual(double expectedSubtotal) {
        assertEquals(expectedSubtotal, world.cart.getSubtotal(), 0.01);
    }

    @Then("shipping should be free")
    public void shippingShouldBeFree() {
        assertEquals(0, world.cart.getShipping(), 0.01);
    }

    @Then("shipping should cost ${int}")
    public void shippingShouldCost(int expectedShipping) {
        assertEquals(expectedShipping, world.cart.getShipping(), 0.01);
    }

    @Then("the error message should be {string}")
    public void theErrorMessageShouldBe(String expectedMessage) {
        assertEquals(expectedMessage, world.errorMessage);
    }
}
