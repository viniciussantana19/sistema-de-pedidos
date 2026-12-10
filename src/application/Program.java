package application;

import model.entities.Client;
import model.entities.Order;
import model.entities.OrderItem;
import model.entities.Product;
import model.enums.OrderStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");


        System.out.println("Enter the client data:");
        System.out.println("Name:");
        String name = sc.nextLine();

        System.out.println("Email:");
        String email = sc.nextLine();

        System.out.println("Birth date (DD/MM/YYYY):");
        LocalDate birthDate = LocalDate.parse(sc.nextLine(),fmt);

        Client client = new Client(name,email,birthDate);

        System.out.println("Enter order data:");
        System.out.println("Status: ");
        OrderStatus status = OrderStatus.valueOf(sc.nextLine());

        System.out.println("How many itens to this order?:");
        int n = sc.nextInt();

        LocalDateTime timeOrder = LocalDateTime.now();

        Order order = new Order(timeOrder,status,client);

        for (int i = 0 ; i < n ; i++){
            System.out.println("Enter #"+(i+1)+" item data:");
            sc.nextLine();
            System.out.println("Product name: ");
            String productName = sc.nextLine();
            System.out.println("Product price:");
            Double price = sc.nextDouble();
            System.out.println("Quantity");
            Integer quantity = sc.nextInt();
            Product product = new Product(productName,price);
            OrderItem orderItem = new OrderItem(quantity, price, product);
            order.addItem(orderItem);
        }

        System.out.println(order);
    }

}
