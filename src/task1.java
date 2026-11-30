import java.math.BigInteger;
import java.util.Scanner;

public class task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        run(scanner);
        scanner.close();
    }

    public static void run(Scanner scanner) {
        System.out.print("Введите N (N > 2): ");
        int n = readInt(scanner);
        while (n <= 2) {
            System.out.print("N должно быть больше 2. Повторите ввод: ");
            n = readInt(scanner);
        }

        BigInteger[] fibonacci = makeFibonacci(n);
        System.out.println("Первые " + n + " чисел Фибоначчи:");
        for (int i = 0; i < fibonacci.length; i++) {
            System.out.print(fibonacci[i] + " ");
        }
        System.out.println();
    }

    private static BigInteger[] makeFibonacci(int n) {
        BigInteger[] result = new BigInteger[n];
        result[0] = BigInteger.ONE;
        result[1] = BigInteger.ONE;

        for (int i = 2; i < result.length; i++) {
            result[i] = result[i - 2].add(result[i - 1]);
        }
        return result;
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Введите целое число: ");
            scanner.next();
        }
        return scanner.nextInt();
    }
}
