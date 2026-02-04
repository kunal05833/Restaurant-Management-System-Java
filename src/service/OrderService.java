package service;

import model.FoodItem;
import model.Order;

public class OrderService {

    public void addItemToOrder(Order order, FoodItem item) {
        if (item != null) {
            order.addItem(item);
            System.out.println(item.getName() + " added to order.");
        } else {
            System.out.println("Invalid item selection.");
        }
    }
}
