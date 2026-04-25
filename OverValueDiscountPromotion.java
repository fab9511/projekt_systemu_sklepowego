import java.util.Objects;

public class OverValueDiscountPromotion implements Promotion {
    private final double threshold;
    private double discount = 0.05;

    public OverValueDiscountPromotion(double threshold) {
        if (threshold <= 0) {
            throw new IllegalArgumentException("Threshold must be greater than 0.");
        }
        this.threshold = threshold;
    }
    public OverValueDiscountPromotion(double threshold, double discount) {
        if (threshold <= 0) {
            throw new IllegalArgumentException("Threshold must be greater than 0.");
        }
        if (discount <= 0 || discount > 1) {
            throw new IllegalArgumentException("Discount must be greater than 0 and less than 1");
        }
        this.threshold = threshold;
        this.discount = discount;
    }

    @Override
    public void apply(ShoppingCart cart) {
        if (cart.getTotal() > threshold) {
            for (PricingProduct p : cart.getPricingProducts()) {
                if (p.isFreeFromPromotion()) continue;
                p.setEffectivePrice(p.getEffectivePrice() * (1-discount));
            }
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(threshold, discount);
    }
}
