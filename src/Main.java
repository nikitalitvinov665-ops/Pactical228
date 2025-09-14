import java.util.Scanner;

public class Main {

    // Метод для вычисления факториала (задача 7)
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Факториал отрицательного числа не определен");
        }
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Задача 3: Массив с инициализацией и цикл for
        System.out.println("=== ЗАДАЧА 3 ===");
        int[] array1 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}; // инициализация как в Си
        int sum = 0;

        for (int i = 0; i < array1.length; i++) {
            sum += array1[i];
        }

        double average = (double) sum / array1.length;
        System.out.println("Массив: {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}");
        System.out.println("Сумма элементов: " + sum);
        System.out.println("Среднее арифметическое: " + average);
        System.out.println();

        // Задача 4: Массив с вводом пользователя
        System.out.println("=== ЗАДАЧА 4 ===");
        System.out.print("Введите размер массива: ");
        int size = scanner.nextInt();
        int[] array2 = new int[size];

        System.out.println("Введите " + size + " элементов массива:");

        // Ввод массива с помощью while
        int i = 0;
        while (i < size) {
            System.out.print("Элемент " + (i + 1) + ": ");
            array2[i] = scanner.nextInt();
            i++;
        }

        // Вычисление суммы, максимума и минимума с помощью do-while
        int sum2 = 0;
        int max = array2[0];
        int min = array2[0];
        int j = 0;

        do {
            sum2 += array2[j];
            if (array2[j] > max) {
                max = array2[j];
            }
            if (array2[j] < min) {
                min = array2[j];
            }
            j++;
        } while (j < size);

        System.out.println("Результаты:");
        System.out.println("Сумма элементов: " + sum2);
        System.out.println("Максимальный элемент: " + max);
        System.out.println("Минимальный элемент: " + min);
        System.out.println();

        // Задача 5: Аргументы командной строки
        System.out.println("=== ЗАДАЧА 5 ===");
        if (args.length > 0) {
            System.out.println("Аргументы командной строки:");
            for (int k = 0; k < args.length; k++) {
                System.out.println("Аргумент " + (k + 1) + ": " + args[k]);
            }
        } else {
            System.out.println("Аргументы командной строки отсутствуют");
        }
        System.out.println();

        // Задача 6: Гармонический ряд
        System.out.println("=== ЗАДАЧА 6 ===");
        System.out.println("Первые 10 чисел гармонического ряда:");
        for (int m = 1; m <= 10; m++) {
            double harmonic = 1.0 / m;
            System.out.printf("H(%d) = %.4f%n", m, harmonic);
        }
        System.out.println();

        // Задача 7: Факториал
        System.out.println("=== ЗАДАЧА 7 ===");
        System.out.print("Введите число для вычисления факториала: ");
        int number = scanner.nextInt();

        try {
            long factResult = factorial(number);
            System.out.println("Факториал числа " + number + " = " + factResult);

            // Демонстрация работы метода для нескольких значений
            System.out.println("Дополнительная проверка:");
            for (int x = 0; x <= 5; x++) {
                System.out.println(x + "! = " + factorial(x));
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        scanner.close();
    }
}
