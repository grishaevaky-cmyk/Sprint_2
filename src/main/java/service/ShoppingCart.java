package service;

import model.Food;

public class ShoppingCart {
    private Food[] products;

    public ShoppingCart(Food[] products) {
        this.products = products;
    }
    public double totalSumWithoutDiscount(){
        double result = 0;
        for (Food product : products) {
            result = result + product.getPrice() * product.getAmount();
        }
        return result;
    }

    public double totalSumWithDiscount(){
        double result = 0;
        for (Food product : products) {
            result = result + (product.getAmount() * (product.getPrice() * (1 - product.getDiscount() / 100)));
        }
        return result;
    }

    public double totalSumVeganOnly(){
        double result = 0;
        for (Food product : products) {
            if (product.isVegetarian()){
                result= result + product.getAmount() * product.getPrice();
            }

        }
        return result;
    }
}
