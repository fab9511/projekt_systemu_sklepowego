import java.util.*;

public class PricingProduct {
    private final Product product;
    private double effectivePrice;
    private boolean freeFromPromotion = false;

    public PricingProduct(Product product) {
        this.product = product;
        this.effectivePrice = product.getBasePrice();
    }

    public PricingProduct(Product product, double effectivePrice) {
        this.product = product;
        setEffectivePrice(effectivePrice);
    }

    public Product getProduct() {
        return product;
    }

    public double getEffectivePrice() { return effectivePrice; }

    public void setEffectivePrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Effective price cannot be negative");
        }
        this.effectivePrice = price;
    }

    public void resetEffectivePrice() {
        this.effectivePrice = product.getBasePrice();
        this.freeFromPromotion = false;
    }

    public static PricingProduct getCheapest(List<PricingProduct> list) {
        PricingProduct cheapest = null;
        ArrayList<PricingProduct> copy = new ArrayList<>(list);
        copy.sort(new ProductComparatorByEffectivePrice());
        cheapest = copy.getLast();
        return cheapest;
    }

    public static ArrayList<PricingProduct> getNCheapest(List<PricingProduct> list, int n) {
        ArrayList<PricingProduct> nCheapest = new ArrayList<>();
        ArrayList<PricingProduct> copy = new ArrayList<>(list);
        copy.sort(new ProductComparatorByEffectivePrice().reversed());


        for (int i = 0; i < n && i < copy.size(); i++) {
            nCheapest.add(copy.get(i));
        }
        return nCheapest;
    }

    public static PricingProduct getCheapestNonZero(List<PricingProduct> list) {
        ArrayList<PricingProduct> copy = new ArrayList<>(list);
        copy.sort(new ProductComparatorByEffectivePrice().reversed());

        for (PricingProduct p : copy) {
            if (p.getEffectivePrice() == 0) continue;
            return p;
        }
        return null;
    }

    public static PricingProduct getMostExpensive(List<PricingProduct> list) {
        PricingProduct mostExpensive = null;
        ArrayList<PricingProduct> copy = new ArrayList<>(list);
        copy.sort(new ProductComparatorByEffectivePrice());
        mostExpensive = copy.getFirst(); // może pomijać te o wartości 0
        return mostExpensive;
    }

    public static ArrayList<PricingProduct> getNMostExpensive(List<PricingProduct> list, int n) {
        ArrayList<PricingProduct> nMostExpensive = new ArrayList<>();
        ArrayList<PricingProduct> copy = new ArrayList<>(list);
        copy.sort(new ProductComparatorByEffectivePrice());

        for (int i = 0; i < n && i < copy.size(); i++) {
            nMostExpensive.add(copy.get(i));
        }
        return nMostExpensive;
    }

    public static double totalSum(List<PricingProduct> list) {
        if (list == null) {
            return 0.0;
        }
        double total = 0.0;
        for ( PricingProduct product : list) {
            total += product.getEffectivePrice();
        }
        return total;
    }

    @Override
    public String toString() {
        return product.getProductName()
                + " | base price: " + product.getBasePrice()
                + " | effective price: " + effectivePrice;
    }

    public static void printProducts(List<PricingProduct> list) {
        for (PricingProduct p : list) {
            System.out.println(p);
        }
    }


    public boolean isFreeFromPromotion() {
        return freeFromPromotion;
    }

    public void setFreeFromPromotion(boolean freeFromPromotion) {
        this.freeFromPromotion = freeFromPromotion;
    }
}
