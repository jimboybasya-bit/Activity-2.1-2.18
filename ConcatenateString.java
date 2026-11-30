import java.util.Scanner;

public class ConcatenateString {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the name: ");
        String name = input.nextLine();

        System.out.print("Enter your favorite color: ");
        String color = input.nextLine();

        System.out.print("Enter your favorite animal: ");
        String animal = input.nextLine();

        System.out.print("Enter your favorite food: ");
        String food = input.nextLine();

        System.out.println("I had a dream that " + name + " ate a colorful animal and said it tasted like food!");
        System.out.println("I had a dream that " + name + " ate a " + color + " " + animal + " and said it tasted like " + food + "!");

        input.close();
    }
}
