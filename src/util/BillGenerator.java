package util;

import model.FoodItem;
import model.Order;

public class BillGenerator {

    public static void generateBill(Order order) {

        System.out.println("\n========= RESTAURANT BILL =========");
        System.out.println("Customer Name : " + order.getCustomer().getName());
        System.out.println("Phone Number  : " + order.getCustomer().getPhone());
        System.out.println("----------------------------------");

        for (FoodItem item : order.getItems()) {
            System.out.println(item.getName() + " - Rs." + item.getPrice());
        }

        System.out.println("----------------------------------");
        System.out.println("Total Amount  : Rs." + order.calculateTotal());
        System.out.println("==================================");
        System.out.println("Thank You! Visit Again!");
    }
}
