public class Product {
    private String productName;
    private double basePrice;

    public Product(String productName, double basePrice) {
        setProductName(productName);
        setBasePrice(basePrice);
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        if (productName == null) {
            throw new IllegalArgumentException("Product name cannot be null");
        }
        this.productName = productName;
    }

    public double getBasePrice() {
        return this.basePrice;
    }

    public void setBasePrice(double basePrice) {
        if (basePrice < 0) {
            throw new IllegalArgumentException("Base price cannot be negative");
        }
        this.basePrice = basePrice;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product other = (Product) o;
        return productName.equalsIgnoreCase(other.productName);
    }

    @Override
    public int hashCode() {
        return productName.hashCode();
    }


    @Override
    public String toString() {
        return "Product -> " +
                "name: '" + productName +
                " | base price: " + basePrice;
    }
}
