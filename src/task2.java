import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        run(scanner);
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.print("Введите размер массива: ");
        int size = readInt(scanner);
        while (size <= 0) {
            System.out.print("Размер должен быть положительным. Повторите ввод: ");
            size = readInt(scanner);
        }

        int[] numbers = new int[size];
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Элемент " + (i + 1) + ": ");
            numbers[i] = readInt(scanner);
        }

        int count = countIncreasingSections(numbers);
        System.out.println("Количество максимальных участков строгого возрастания длиной от 2: " + count);
    }

    private static int countIncreasingSections(int[] numbers) {
        int count = 0;
        boolean insideSection = false;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > numbers[i - 1]) {
                if (!insideSection) {
                    count++;
                    insideSection = true;
                }
            } else {
                insideSection = false;
            }
        }
        return count;
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Введите целое число: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}
