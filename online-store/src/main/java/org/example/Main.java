package org.example;

import org.example.model.Cart;
import org.example.model.Category;
import org.example.model.Order;
import org.example.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final List<Product> catalog = new ArrayList<>();
    private static final List<Order> orderHistory = new ArrayList<>();

    public static void main(String[] args) {
        initializeCatalog();

        Scanner scanner = new Scanner(System.in);
        Cart cart = new Cart();

        while (true) {
            System.out.println("\n---------------------------------");
            System.out.println("Головне Меню:");
            System.out.println("1 - Переглянути список товарів");
            System.out.println("2 - Знайти товар (за назвою або категорією)");
            System.out.println("3 - Переглянути кошик");
            System.out.println("4 - Додати товар до кошика");
            System.out.println("5 - Видалити товар з кошика");
            System.out.println("6 - Зробити замовлення");
            System.out.println("7 - Історія замовлень");
            System.out.println("0 - Вийти");
            System.out.print("Ваш вибір: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Будь ласка, введіть число.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.println("\n--- Список товарів ---");
                    for (Product product : catalog) {
                        System.out.println(product);
                    }
                    break;
                case 2:
                    System.out.println("Введіть назву товару або категорію для пошуку:");
                    String query = scanner.nextLine().toLowerCase();
                    boolean found = false;
                    for (Product p : catalog) {
                        if (p.getName().toLowerCase().contains(query) ||
                                p.getCategory().getName().toLowerCase().contains(query)) {
                            System.out.println(p);
                            found = true;
                        }
                    }
                    if (!found) System.out.println("Товарів не знайдено.");
                    break;
                case 3:
                    System.out.println("\n--- Ваш Кошик ---");
                    System.out.println(cart);
                    break;
                case 4:
                    System.out.println("Введіть ID товару для додавання:");
                    try {
                        int addId = Integer.parseInt(scanner.nextLine());
                        Product productToAdd = findProductById(addId);
                        if (productToAdd != null) {
                            cart.addProduct(productToAdd);
                            System.out.println("Товар додано!");
                        } else {
                            System.out.println("Товар з таким ID не знайдено");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Невірний формат ID.");
                    }
                    break;
                case 5:
                    System.out.println("Введіть ID товару для видалення:");
                    try {
                        int removeId = Integer.parseInt(scanner.nextLine());
                        cart.removeProductById(removeId);
                        System.out.println("Якщо товар був у кошику, його видалено.");
                    } catch (NumberFormatException e) {
                        System.out.println("Невірний формат ID.");
                    }
                    break;
                case 6:
                    if (cart.getProducts().isEmpty()) {
                        System.out.println("Кошик порожній. Додайте товари перед оформленням.");
                    } else {
                        Order order = new Order(cart);
                        orderHistory.add(order);
                        System.out.println("Замовлення успішно оформлено!");
                        System.out.println(order);
                        cart.clear();
                    }
                    break;

                case 7:
                    System.out.println("\n--- Історія замовлень ---");
                    if (orderHistory.isEmpty()) {
                        System.out.println("Історія порожня.");
                    } else {
                        for (Order pastOrder : orderHistory) {
                            System.out.println(pastOrder);
                            System.out.println("-----------------");
                        }
                    }
                    break;

                case 0:
                    System.out.println("Дякуємо, що використовували наш магазин!");
                    return;
                default:
                    System.out.println("Невідома опція. Спробуйте ще раз.");
                    break;
            }
        }
    }

    private static void initializeCatalog() {
        Category electronics = new Category(1, "Електроніка");
        Category smartphones = new Category(2, "Смартфони");
        Category accessories = new Category(3, "Аксесуари");

        catalog.add(new Product(1, "Ноутбук", 19999.99, "Високопродуктивний ноутбук", electronics));
        catalog.add(new Product(2, "Смартфон", 12999.50, "Смартфон з великим екраном", smartphones));
        catalog.add(new Product(3, "Навушники", 2499.00, "Бездротові навушники", accessories));
    }

    private static Product findProductById(int id) {
        for (Product p : catalog) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }
}
