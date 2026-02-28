package teme.w05_oop2.ex3_store;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private Customer customer;
    private Product product;
    private List<Product> shoppingList = new ArrayList<>();
    private int indexOfProducts = 0;
    private int indexOfDiscounts = 0;
    private List<Double> discounts = new ArrayList<>();

    public Cart(Customer customer) {
        this.customer = customer;
    }

    public void addProduct(Product p) {
        this.product = p;
        shoppingList.add(p);
        indexOfProducts++;
    }

    public void removeProduct(Product p) {
        this.product = p;
        shoppingList.remove(p);
        indexOfProducts--;
    }

    public void addDiscount(Discount d) {
        discounts.add(d.computePriceAfterDiscount());
        indexOfDiscounts++;
    }

    public void removeDiscount(Discount d) {
        discounts.remove(d.computePriceAfterDiscount());
        indexOfDiscounts--;
    }

    public double computeProductsPrice() {
        double productPrice = 0.0;
        for (int i = 0; i < indexOfProducts; i++) {
            Product product = (Product) shoppingList.get(i);
            productPrice += product.getPrice();
        }
        return productPrice;
    }

    public double computeTotalPrice() {
        double finalPrice = computeProductsPrice();
        if (indexOfProducts > 0 && indexOfDiscounts > 0) {
            for (int i = 0; i < discounts.size(); i++) {
                if (discounts.get(i) >= computeProductsPrice()) {
                    return 0;
                }

                if (discounts.get(i) >= 1) {
                    finalPrice -= discounts.get(i);
                } else {
                    finalPrice = finalPrice - finalPrice * discounts.get(i);
                }
            }
        }
        return finalPrice;
    }

    private String showListProducts() {
        String allProducts = "";
        for (int i = 0; i < indexOfProducts; i++) {
            allProducts += shoppingList.get(i) + "\n";
        }
        return allProducts;
    }

    private String showDiscounts() {
        String allDiscounts = "";
        for (int i = 0; i < discounts.size(); i++) {
            if (discounts.get(i) >= 1) {
                allDiscounts += "Fixed Discount: " + discounts.get(i) + "\n";
            } else {
                allDiscounts += "Percentage Discount: " + discounts.get(i) * 100 + "\n";
            }
        }
        return allDiscounts;
    }

    public String generateInvoice() {
        return "\n" + customer.toString() + "\n" +
                "\n" + showListProducts() +
                "\nTotal price without discounts is: " + computeProductsPrice() +
                "\nDiscounts: " +
                "\n" + showDiscounts() +
                "\n=========================================" +
                "\nTotal price with discounts is: " + String.format("%.2f", computeTotalPrice()) +
                "\n=========================================";

    }
}
