package model;

import model.constants.Colour;
import model.constants.Discount;

public class Apple extends Food {
    private String colour;

    public Apple (int amount, double price, String colour) {
        this.colour = colour;
        this.amount = amount;
        this.price = price;
        isVegetarian = true;
    }

    @Override
    public double getDiscount() {
        if (colour.equals(Colour.RED)) {
            return Discount.DISCOUNT;
        } else {
            return 0;
        }
    }
}
