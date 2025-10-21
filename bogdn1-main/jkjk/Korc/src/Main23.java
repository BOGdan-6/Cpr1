import java.util.Scanner;

public class Main23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите количество яиц в холодильнике: ");
        int eggsCount = scanner.nextInt();

        if (eggsCount > 3) {
            System.out.println("Рекомендую приготовить омлет.");
        } else {
            System.out.println("Рекомендую позавтракать бутербродами.");
        }
        System.out.println("Приятного аппетита!");

        scanner.close();
    }
}