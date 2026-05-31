import model.Apple;
import model.Food;
import model.Meat;
import service.ShoppingCart;

import static model.constants.Colour.GREEN;
import static model.constants.Colour.RED;

public class Main {
    public static void main(String[] args) {
        Meat meat = new Meat(5, 100);
        Apple redApple = new Apple(10, 50, RED);
        Apple greenApple = new Apple(8, 60, GREEN);

        Food[] products = {meat, redApple, greenApple};

        ShoppingCart shoppingCart= new ShoppingCart(products);
        System.out.println(shoppingCart.totalSumWithoutDiscount());
        System.out.println(shoppingCart.totalSumWithDiscount());
        System.out.println(shoppingCart.totalSumVeganOnly());
    }
}
