public class Main {
    public static void main() {
        Product apple = new Product("Apple", 2.0);
        Product banana = new Product("Banana", 1.5);
        Product orange = new Product("Orange", 3.0);
        Product chocolate = new Product("Chocolate", 5.0);

        ShoppingCart cart = new ShoppingCart();

        cart.addProduct(apple);
        cart.addProduct(banana);
        cart.addProduct(new PricingProduct(apple, 1.8));

        System.out.println("=== Produkty w koszyku ===");
        PricingProduct.printProducts(cart.getPricingProducts());
        System.out.println("Suma przed promocjami: " + cart.getTotal());

        cart.addPromotion(new Buy3CheapestFree());
        cart.addPromotion(new OverValueDiscountPromotion(10.0, 0.10));
        cart.addPromotion(new PercentageDiscountOfTheProductPromotion(0.5, "Chocolate"));
        cart.addPromotion(new FreeProductPromotion(12.0, new Product("Candy", 2.0)));

        cart.addProduct(orange);   //reset koszyka
        cart.removeProduct(orange);


        System.out.println("\n=== Produkty po zastosowaniu promocji ===");
        PricingProduct.printProducts(cart.getPricingProducts());
        System.out.println("Suma po promocjach: " + cart.getTotal());
    }
}
