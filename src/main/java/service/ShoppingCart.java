package service;

import model.Food;

public class ShoppingCart {

    private Food[] eat;

    public ShoppingCart(Food[] eat) {
        this.eat = eat;
    }

    public double getFullPrice() {
        double result = 0;
        for (Food item : eat) {
            result += item.getAmount() * item.getPrice();
        }
        return result;
    }

    public double getPriceWithDiscount() {
        double result = 0;
        for (Food item : eat) {
            result += item.getAmount() * (item.getPrice() - item.getPrice() * item.getDiscount() / 100);
        }
        return result;
    }

    public double getPriceVegetarian() {
        double result = 0;
        for (Food item : eat) {
            if (item.isVegetarian()) {
                result += item.getAmount() * item.getPrice();
            }
        }
        return result;
    }


}
