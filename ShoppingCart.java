import java.util.*;

public class ShoppingCart {
    private ArrayList<PricingProduct>  pricingProducts;
    private Set<Promotion>  promotions;

    public ShoppingCart() {
        pricingProducts = new ArrayList<>();
        promotions = new HashSet<>();
    }

    public ShoppingCart(ArrayList<PricingProduct> pricingProducts) {
        this.pricingProducts = new ArrayList<PricingProduct>(pricingProducts);
        promotions = new HashSet<>();
    }

    public void addProduct(Product product) {
            pricingProducts.add(new PricingProduct(product));
            applyPromotions();
    }

    public void addProduct(PricingProduct product) {
        pricingProducts.add(product);
        applyPromotions();
    }

    public ArrayList<PricingProduct> getProducts() {
        return new ArrayList<>(pricingProducts);
    }

    public void removeProduct(Product product) {
        for (int i = 0; i < pricingProducts.size(); i++) {
            PricingProduct p = pricingProducts.get(i);
            if (p.getProduct().equals(product)) {
                pricingProducts.remove(i);
                break;
            }
        }

        applyPromotions();

    }

    public ArrayList<PricingProduct> getPricingProducts() {
        return new ArrayList<>(pricingProducts);
    }

    public void removeProductAll(Product product) {
        pricingProducts.removeIf(p -> p.getProduct().equals(product));
    }

    private void sortProducts() {
        this.pricingProducts.sort(new ProductComparatorByEffectivePrice());
    }

    public void addPromotion(Promotion promotion) {
        this.promotions.add(promotion);
        applyPromotions();
    }

    public void removePromotion(Promotion promotion) {
        this.promotions.remove(promotion);
        applyPromotions();
    }

    public Set<Promotion> getPromotions() {
        return new HashSet<>(promotions);
    }

    public void applyPromotions() {
        removeFreeProducts();
        resetEffectivePrices();

        for(Promotion promotion : this.promotions) {
            promotion.apply(this);
        }

        sortProducts();
    }

    private void removeFreeProducts() {
        pricingProducts.removeIf(p -> p.isFreeFromPromotion());
    }

    private void resetEffectivePrices() {
        for (PricingProduct p : pricingProducts) {
            p.resetEffectivePrice();
        }
    }

    public double getTotal() {
        return PricingProduct.totalSum(pricingProducts);
    }

}
