import java.util.Scanner;

public class task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        run(scanner);
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.print("Введите число строк M: ");
        int rows = readPositiveInt(scanner);
        System.out.print("Введите число столбцов N: ");
        int columns = readPositiveInt(scanner);

        int[][] matrix = new int[rows][columns];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = 5 * (j + 1);
            }
        }

        System.out.println("Матрица:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }

    private static int readPositiveInt(Scanner scanner) {
        int value = readInt(scanner);
        while (value <= 0) {
            System.out.print("Число должно быть положительным. Повторите ввод: ");
            value = readInt(scanner);
        }
        return value;
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Введите целое число: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}
