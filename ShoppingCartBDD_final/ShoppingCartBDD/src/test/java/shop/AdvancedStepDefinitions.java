package shop;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Task 2 - Intermediate step definitions.
 *
 * Adds a DataTable step (2B), a custom @ParameterType (2C) used in more than one
 * step, discount-code handling, and a flexible "outcome" check used by the
 * Scenario Outline (2A). Shared state comes from the injected {@link World} (2G).
 */
public class AdvancedStepDefinitions {

    private final World world;

    public AdvancedStepDefinitions(World world) {
        this.world = world;
    }

    /**
     * Task 2C - Custom parameter type.
     * Parses money such as "$12.50" or "76.00" into a double. Used by the
     * "subtotal" and "total" steps below (two uses satisfy the requirement).
     */
    @ParameterType("\\$?(\\d+(?:\\.\\d{1,2})?)")
    public Double money(String amount) {
        return Double.parseDouble(amount.replace("$", ""));
    }

    @Given("an empty cart")
    public void anEmptyCart() {
        world.cart.clear();
    }

    /**
     * Task 2B - DataTable step read with asMaps().
     * Columns: item | quantity.
     */
    @When("the customer adds these items:")
    public void theCustomerAddsTheseItems(DataTable table) {
        List<Map<String, String>> rows = table.asMaps();
        for (Map<String, String> row : rows) {
            String item = row.get("item");
            int quantity = Integer.parseInt(row.get("quantity"));
            world.cart.addItem(item, quantity);
        }
    }

    /**
     * Outline helper that tolerates a quantity of 0 (meaning "do not add this
     * item"), so one Examples table can mix several item combinations.
     */
    @When("the customer puts {int} {string} in the cart")
    public void theCustomerPutsInTheCart(int quantity, String item) {
        if (quantity > 0) {
            world.cart.addItem(item, quantity);
        }
    }

    @When("the customer applies the code {string}")
    public void theCustomerAppliesTheCode(String code) {
        if (code == null || code.isBlank() || code.equals("NONE")) {
            world.cart.applyCode(null);
            return;
        }
        try {
            world.cart.applyCode(code);
        } catch (IllegalArgumentException e) {
            world.errorMessage = e.getMessage();
            world.lastException = e;
        }
    }

    // Uses the custom {money} parameter type (use #1).
    @Then("the subtotal should be {money}")
    public void theSubtotalShouldBe(Double expected) {
        assertEquals(expected, world.cart.getSubtotal(), 0.01);
    }

    // Uses the custom {money} parameter type (use #2).
    @Then("the total should be {money}")
    public void theTotalShouldBe(Double expected) {
        assertEquals(expected, world.cart.getTotal(), 0.01);
    }

    /**
     * Flexible outcome check for the Scenario Outline: a value starting with "$"
     * is compared against the payable total; anything else is compared against
     * the error message the cart produced (e.g. "Invalid code").
     */
    @Then("the outcome should be {string}")
    public void theOutcomeShouldBe(String outcome) {
        if (outcome.startsWith("$")) {
            double expected = Double.parseDouble(outcome.replace("$", ""));
            assertNull(world.errorMessage,
                "Expected a total but the cart reported an error: " + world.errorMessage);
            assertEquals(expected, world.cart.getTotal(), 0.01);
        } else {
            assertEquals(outcome, world.errorMessage);
        }
    }
}
