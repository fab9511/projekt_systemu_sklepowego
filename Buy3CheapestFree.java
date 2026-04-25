import java.util.List;
import java.util.Objects;

public class Buy3CheapestFree implements Promotion {

    public Buy3CheapestFree() {
    }

    public void apply(ShoppingCart cart) {
        List<PricingProduct> products = cart.getPricingProducts();
        if (products.size() < 3) {
            return;
        }
        int count = 0;
        for (PricingProduct p : products) {
            if (p.getEffectivePrice() > 0) {
                count++;
            }
            if (count == 3) {
                break;
            }
        }
        if (count >= 3 ) {
            PricingProduct cheapest = PricingProduct.getCheapestNonZero(products);
            if (cheapest != null) {
                cheapest.setEffectivePrice(0.0);
            }
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        return o instanceof Buy3CheapestFree;
    }

    @Override
    public int hashCode() {
        return Objects.hash("Buy3CheapestFree");
    }
}

