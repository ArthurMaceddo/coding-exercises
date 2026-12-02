package section12.ex03;

import section12.ex03.entities.Client;
import section12.ex03.entities.Order;
import section12.ex03.entities.OrderItem;
import section12.ex03.entities.Product;
import section12.ex03.enums.OrderStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args){

        DateTimeFormatter sdf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter client data: ");
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.next();
        System.out.print("Birth Date (DD/MM/YYYY): ");
        LocalDate birthDate = LocalDate.parse(sc.next(), sdf);

        Client c1 = new Client(name, birthDate, email);

        System.out.println("Enter order data: ");
        System.out.print("Status: ");
        OrderStatus status = OrderStatus.valueOf(sc.next());

        Order order = new Order(LocalDateTime.now(), status, c1);

        System.out.print("How many items to this order? ");
        int quantity = sc.nextInt();

        for( int i = 1; i <= quantity; i++){
            System.out.print("Enter #"+i+" item data");
            System.out.print("Product name: ");
            sc.nextLine();
            String productName = sc.next();
            System.out.print("Product price: ");
            Double productPrice = sc.nextDouble();

            Product p1 = new Product(productName, productPrice);

            System.out.print("Quantity: ");
            int productQuantity = sc.nextInt();

            OrderItem orderItem = new OrderItem(productQuantity, productPrice, p1);

            order.addItem(orderItem);

        }
        System.out.println();

        System.out.println("ORDER SYMMARY: ");
        System.out.println(order);


        sc.close();
        }

    }

