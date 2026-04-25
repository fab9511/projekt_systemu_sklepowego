import java.util.*;

public class PercentageDiscountOfTheProductPromotion implements Promotion {
    private final double discount;
    private final String freeProduct;

    public PercentageDiscountOfTheProductPromotion(double discount, String freeProduct) {
        if  (discount <= 0 || discount > 1) {
            throw new IllegalArgumentException("Discount must be greater than 0 and less than 1");
        }
        else if  (freeProduct == null || freeProduct.isEmpty()) {
            throw new IllegalArgumentException("FreeProduct cannot be null or empty.");
        }
        this.discount = discount;
        this.freeProduct = freeProduct;
    }

    @Override
    public void apply(ShoppingCart cart) {

        for (PricingProduct p : cart.getPricingProducts()) {

            if (p.getProduct().getProductName().equals(freeProduct)) {

                double base = p.getProduct().getBasePrice();
                double discounted = base * (1.0 - discount);

                p.setEffectivePrice(discounted);
            }
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(freeProduct, discount);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PercentageDiscountOfTheProductPromotion)) return false;
        PercentageDiscountOfTheProductPromotion other = (PercentageDiscountOfTheProductPromotion) o;
        return Double.compare(discount, other.discount) == 0 &&
                Objects.equals(freeProduct, other.freeProduct);
    }

}
