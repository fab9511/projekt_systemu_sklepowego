import java.util.Comparator;

public class ProductComparator implements Comparator<Product> {
    public int compare(Product p1, Product p2) {
        int cmp = Double.compare(p2.getBasePrice(), p1.getBasePrice());
        if  (cmp == 0) {
            return p1.getProductName().compareTo(p2.getProductName());
        }
        return cmp;
    }
}
