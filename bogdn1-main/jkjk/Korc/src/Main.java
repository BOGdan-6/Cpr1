import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите сумму в рублях: ");
        double rubles = scanner.nextDouble();

        System.out.print("Введите курс доллара: ");
        double rateUSD = scanner.nextDouble();

        double dollars = rubles / rateUSD;

        System.out.printf("У вас на счету %.2f рублей. В долларах это %.2f долларов. Так держать!\n", rubles, dollars);

        scanner.close();
    }
}