import java.util.Objects;

public class FreeProductPromotion implements Promotion {
    private final Product freeProduct;
    private final double threshold;

    public FreeProductPromotion(double threshold, Product freeProduct) {
        if (threshold <= 0) {
            throw new IllegalArgumentException("Threshold must be greater than 0.");
        }
        this.threshold = threshold;

        if (freeProduct == null) {
            throw new IllegalArgumentException("FreeProduct must not be null.");
        }
        this.freeProduct = freeProduct;

    }

    @Override
    public void apply(ShoppingCart cart) {
        if (cart.getTotal() > threshold) {
            PricingProduct freePricingProduct = new PricingProduct(freeProduct, 0.0);
            freePricingProduct.setFreeFromPromotion(true);
            cart.addProduct(freePricingProduct);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FreeProductPromotion)) return false;
        FreeProductPromotion other = (FreeProductPromotion) o;
        return Double.compare(threshold, other.threshold) == 0 &&
                freeProduct.equals(other.freeProduct);
    }

    @Override
    public int hashCode() {
        return Objects.hash(freeProduct, threshold);
    }
}
