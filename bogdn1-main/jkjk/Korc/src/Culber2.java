import java.util.Scanner;

public class Culber2{
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Какая сейчас погода: ");
    String weather = scanner.nextLine();

    if (weather.equalsIgnoreCase("Дождь")) {
        System.out.println("Беру с собой зонт");
    } else {
        System.out.println("Иду налегке");
    }

    System.out.println("Люблю гулять!");

    scanner.close();
}
}