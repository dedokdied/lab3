import java.util.Scanner;

// точка входа, отвечает только за ввод и запуск системы
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== ПИЦЦЕРИЯ: Многопоточная обработка заказов ===\n");

        // считываем параметры системы напрямую, без вспомогательных методов
        System.out.print("Введите число клиентов (генераторов): ");
        int clients = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Введите число поваров (обработчиков): ");
        int chefs = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Введите заказов на одного клиента: ");
        int ordersPerClient = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Вместимость очереди заказов: ");
        int queueCapacity = Integer.parseInt(scanner.nextLine().trim());

        scanner.close();

        // создаем и запускаем систему
        PizzeriaSystem system = new PizzeriaSystem(clients, chefs, ordersPerClient, queueCapacity);
        system.start();
        system.waitForCompletion();
    }
}