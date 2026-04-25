import java.util.Comparator;

public class ProductComparatorByEffectivePrice  implements Comparator<PricingProduct> {
    public int compare(PricingProduct p1, PricingProduct p2) {
        int cmp = Double.compare(p2.getEffectivePrice(), p1.getEffectivePrice());
        if  (cmp == 0) {
            return p1.getProduct().getProductName().compareTo(p2.getProduct().getProductName());
        }
        return cmp;
    }
}
