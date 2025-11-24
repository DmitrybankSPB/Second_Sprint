import model.Apple;
import model.Food;
import model.Meat;
import model.constant.Colour;
import service.ShoppingCart;

import java.awt.*;

public class Main {

    public static void main (String[] args) {

        Meat meat = new Meat(5, 100);
        Apple appRed = new Apple(10,50, Colour.RED);
        Apple appGreen = new Apple(8,60, Colour.GREEN);

        Food[] eat = {meat, appRed, appGreen};

        ShoppingCart cart = new ShoppingCart(eat);

        System.out.println("Общая сумма товаров без скидки = " + cart.getFullPrice());
        System.out.println("Сумма товаров со скидкой = " + cart.getPriceWithDiscount());
        System.out.println("Сумма всех вегетарианских продуктов без скидки = " + cart.getPriceVegetarian());
    }
}
