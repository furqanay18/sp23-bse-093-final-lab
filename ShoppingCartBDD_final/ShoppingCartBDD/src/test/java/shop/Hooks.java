package shop;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

/**
 * Task 2D - Hooks.
 *
 * Hooks are kept in their own class (separate from the step logic) so the
 * lifecycle is easy to see. The same shared {@link World} is injected here and
 * into every step class by picocontainer, so a fresh cart created in @Before is
 * the one the steps use.
 */
public class Hooks {

    private final World world;

    public Hooks(World world) {
        this.world = world;
    }

    @Before
    public void createFreshCart() {
        world.reset();
    }

    @After
    public void cleanUp() {
        if (world.cart != null) {
            world.cart.clear();
        }
    }

    @AfterStep
    public void reportFailedStep(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.attach(
                "A step failed in scenario: " + scenario.getName(),
                "text/plain",
                "Step Failure"
            );
        }
    }
}
