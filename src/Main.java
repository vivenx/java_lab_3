import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nЛабораторная работа №3");
            System.out.println("1 — Задание 1: числа Фибоначчи");
            System.out.println("2 — Задание 2: возрастающие участки");
            System.out.println("3 — Задание 3: преобразование массива");
            System.out.println("4 — Задание 4: матрица");
            System.out.println("0 — Выход");
            System.out.print("Выберите задание: ");
            choice = readInt(scanner);

            if (choice == 1) {
                task1.run(scanner);
            } else if (choice == 2) {
                task2.run(scanner);
            } else if (choice == 3) {
                task3.run(scanner);
            } else if (choice == 4) {
                task4.run(scanner);
            } else if (choice != 0) {
                System.out.println("Такого пункта меню нет.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Введите целое число: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}
