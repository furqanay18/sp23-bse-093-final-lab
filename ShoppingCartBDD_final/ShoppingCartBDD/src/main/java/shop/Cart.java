package shop;

import java.util.HashMap;
import java.util.Map;

/**
 * Shopping Cart - System Under Test.
 *
 * All business logic lives here so the Cucumber step definitions stay thin.
 * Catalogue: Pen $2, Notebook $5, Backpack $40, Headphones $60.
 * Rules: max 10 of any one item, discount codes SAVE10 / SAVE20,
 * and $5 shipping that becomes free once the discounted subtotal reaches $50.
 */
public class Cart {

    private final Map<String, Integer> items = new HashMap<>();

    private final Map<String, Double> catalogue = Map.of(
        "Pen", 2.0,
        "Notebook", 5.0,
        "Backpack", 40.0,
        "Headphones", 60.0
    );

    /** Discount code currently applied to the cart (null means none). */
    private String discountCode;

    public void addItem(String item, int quantity) {

        if (quantity < 1) {
            throw new IllegalArgumentException(
                "Quantity must be at least 1"
            );
        }

        if (!catalogue.containsKey(item)) {
            throw new IllegalArgumentException("Item not found");
        }

        int currentQuantity = items.getOrDefault(item, 0);

        if (currentQuantity + quantity > 10) {
            throw new IllegalArgumentException(
                "Maximum quantity is 10"
            );
        }

        items.put(item, currentQuantity + quantity);
    }

    public void removeItem(String item) {

        if (!items.containsKey(item)) {
            throw new IllegalArgumentException(
                "Item not found in cart"
            );
        }

        items.remove(item);
    }

    public int getQuantity(String item) {
        return items.getOrDefault(item, 0);
    }

    public boolean containsItem(String item) {
        return items.containsKey(item);
    }

    public double getSubtotal() {

        double subtotal = 0;

        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            double price = catalogue.get(entry.getKey());
            subtotal += price * entry.getValue();
        }

        return subtotal;
    }

    /**
     * Apply a discount code. Unknown codes are rejected.
     *   SAVE10 - 10% off any subtotal.
     *   SAVE20 - 20% off, but only when the subtotal is $100 or more
     *            (below that threshold the code is accepted but gives no reduction).
     */
    public void applyCode(String code) {

        if (code == null || code.isBlank()) {
            this.discountCode = null;
            return;
        }

        if (!code.equals("SAVE10") && !code.equals("SAVE20")) {
            throw new IllegalArgumentException("Invalid code");
        }

        this.discountCode = code;
    }

    public String getDiscountCode() {
        return discountCode;
    }

    /** Subtotal after the active discount code has been taken into account. */
    public double getDiscountedSubtotal() {

        double subtotal = getSubtotal();

        if ("SAVE10".equals(discountCode)) {
            return subtotal * 0.90;
        }

        if ("SAVE20".equals(discountCode) && subtotal >= 100) {
            return subtotal * 0.80;
        }

        return subtotal;
    }

    public double getShipping() {

        if (items.isEmpty()) {
            return 0;
        }

        return getDiscountedSubtotal() >= 50 ? 0 : 5;
    }

    public double getTotal() {
        return getDiscountedSubtotal() + getShipping();
    }

    public void clear() {
        items.clear();
        discountCode = null;
    }
}
