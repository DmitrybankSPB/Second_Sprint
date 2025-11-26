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

        System.out.printf("Общая сумма товаров без скидки = %.2f%n", cart.getFullPrice());
        System.out.printf("Сумма товаров со скидкой = %.2f%n", cart.getPriceWithDiscount());
        System.out.printf("Сумма всех вегетарианских продуктов без скидки = %.2f%n", cart.getPriceVegetarian());
    }
}
