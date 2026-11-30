import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        run(scanner);
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.print("Введите размер массива A: ");
        int size = readInt(scanner);
        while (size <= 0) {
            System.out.print("Размер должен быть положительным. Повторите ввод: ");
            size = readInt(scanner);
        }

        int[] a = new int[size];
        for (int i = 0; i < a.length; i++) {
            System.out.print("A[" + (i + 1) + "] = ");
            a[i] = readInt(scanner);
        }

        int[] b = transform(a);
        System.out.println("Массив B:");
        for (int i = 0; i < b.length; i++) {
            System.out.print(b[i] + " ");
        }
        System.out.println();
    }

    public static int[] transform(int[] a) {
        int[] b = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            if (a[i] > 10) {
                b[i] = a[i] % 10;
            } else {
                b[i] = a[i] + 9;
            }
        }
        return b;
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Введите целое число: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}
