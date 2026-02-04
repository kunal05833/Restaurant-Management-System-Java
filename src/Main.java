import model.Customer;
import model.Order;
import service.MenuService;
import service.OrderService;
import util.BillGenerator;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Restaurant !");

        System.out.print("Enter Customer Name  : ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number  : ");
        String phone = sc.nextLine();

        Customer customer = new Customer(name, phone);
        Order order = new Order(customer);

        MenuService menuService = new MenuService();
        OrderService orderService = new OrderService();

        int choice;
        do {
            menuService.showMenu();
            System.out.print("Enter item id to order (0 to finish): ");
            choice = sc.nextInt();

            if (choice != 0) {
                orderService.addItemToOrder(order, menuService.getItemById(choice));
            }
        } while (choice != 0);

        BillGenerator.generateBill(order);
        sc.close();
    }
}
