import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input 3 numbers
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();

        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        System.out.print("Enter third number: ");
        int num3 = scanner.nextInt();

        // Find largest
        int largest = Math.max(num1, Math.max(num2, num3));

        // Print result
        System.out.println(
                (num1 == num2 && num2 == num3)
                        ? "All numbers are equal"
                        : "The largest number is: " + largest
        );

        scanner.close();
    }
}
























