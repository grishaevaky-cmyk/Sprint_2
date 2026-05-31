package model;

import static model.constants.Colour.RED;
import static model.constants.Discount.NO_DISCOUNT;
import static model.constants.Discount.RED_APPLE_DISCOUNT;

public class Apple extends Food {
    private String colour;

    public Apple(int amount, double price, String colour) {
        super(amount, price, true);
        this.colour = colour;
    }

    @Override
    public double getDiscount() {
        if (this.colour.equals(RED)) {
            return RED_APPLE_DISCOUNT;
        }
        return NO_DISCOUNT;
    }
}
