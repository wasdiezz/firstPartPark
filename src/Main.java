import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println("Сумма от 1 до n");
        int frstSum = 0;
        for (int i = 1; i <= n; i++) {
            frstSum += i;
        }
        System.out.println(frstSum);

        System.out.println("Сумма квадратов нечётных ≤ n");
        int secondSum = 0;
        for (int i = 1; i <= n; i+=2) {
            if (i % 2 != 0) {
                secondSum += Math.pow(i, 2);
            }
        }
        System.out.println(secondSum);


        System.out.println("Факториал n (0 ≤ n ≤ 20)");
        if (n < 0 || n > 20) {
            System.out.println("Число не удовлетворяет условию");
        } else{
            long thirdSum = 1;
            for (int i = 1; i <= n; i++) {
                thirdSum *= i;
            }
            System.out.println(thirdSum);
        }

        System.out.println("Среднее арифметическое n чисел");

        int fourthSum = 0;

        for (int i = 1; i <= n; i++) {
            System.out.println("Введите число " + i + ": ");
            int numbrr = sc.nextInt();
            fourthSum += numbrr;
        }

        double average = fourthSum / n;

        System.out.printf("%.3f", average);


    }
}