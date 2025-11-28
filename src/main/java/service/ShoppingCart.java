package service;

import model.Discountable;
import model.Food;

public class ShoppingCart {
    Food[] foodBox;

    public ShoppingCart(Food[] foodBox) {
        this.foodBox = foodBox;
    }

    public double getTotalAmount () {
        double total = 0;
        for (int i = 0; i< foodBox.length; i++) {
            Food food = foodBox [i];
            total=total+food.getAmount() * food.getPrice();
        }
        return total;
    }
    public double getDiscountPrice () {
        double total = 0;
        for (int i = 0; i< foodBox.length; i++) {
            Food food = foodBox [i];
            total = total + food.getAmount() * food.getPrice() * (1 - food.getDiscount()/100);
      }
        return total;
    }
    public double getVegetarianTotalPrice () {
        double total = 0;
        for (int i = 0; i< foodBox.length; i++) {
            Food food = foodBox[i];
            if (food.isVegetarian()) {
                total = food.getAmount() * food.getPrice();
                }
        }
            return total;
    }
}
