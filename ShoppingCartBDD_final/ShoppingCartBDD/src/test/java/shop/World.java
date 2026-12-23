package shop;

/**
 * Shared state injected into every step-definition class by cucumber-picocontainer.
 * It holds the cart under test plus any error caught while exercising it,
 * so expected-error scenarios can assert on what the cart refused to do.
 */
public class World {

    public Cart cart;
    public String errorMessage;
    public Exception lastException;

    public void reset() {
        cart = new Cart();
        errorMessage = null;
        lastException = null;
    }
}
