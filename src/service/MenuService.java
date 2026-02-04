package service;

import model.FoodItem;
import java.util.ArrayList;
import java.util.List;

public class MenuService {
    private List<FoodItem> menu = new ArrayList<>();

    public MenuService() {
        menu.add(new FoodItem(1, "Burger", 120));
        menu.add(new FoodItem(2, "Pizza", 250));
        menu.add(new FoodItem(3, "Pasta", 180));
        menu.add(new FoodItem(4, "Cold Drink", 50));
    }

    public void showMenu() {
        System.out.println("\n----- MENU -----");
        for (FoodItem item : menu) {
            item.display();
        }
    }

    public FoodItem getItemById(int id) {
        for (FoodItem item : menu) {
            if (item.getId() == id)
                return item;
        }
        return null;
    }
}
