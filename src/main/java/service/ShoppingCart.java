package service;

import model.Food;

public class ShoppingCart {

    private Food[] eat;

    public ShoppingCart(Food[] eat) {
        this.eat = eat;
    }

    public double getFullPrice() {
        double result = 0;
        for (int i = 0; i < eat.length; i++) {
            result = result + eat[i].getAmount()*eat[i].getPrice();
        }
        return result;
    }

    public double getPriceWithDiscount() {
        double result = 0;
        for (int i = 0; i < eat.length; i++) {
            result = result + eat[i].getAmount() * (eat[i].getPrice() - eat[i].getPrice() * eat[i].getDiscount() / 100);
        }
        return result;
    }

    public double getPriceVegetarian() {
        double result = 0;
        for (int i = 0; i < eat.length; i++) {
            if (eat[i].isVegetarian()) {
                result = result + eat[i].getAmount() * eat[i].getPrice();
            }
        }
        return result;
    }


}
