import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

                // Input
                System.out.print("Enter a string: ");
                String input = sc.nextLine();

                // Reverse the string using StringBuilder
                String reversed = new StringBuilder(input).reverse().toString();

                // Check if palindrome
                if (input.equals(reversed)) {
                    System.out.println("The input string is a palindrome");
                } else {
                    System.out.println("The input string is not a palindrome");
                }

                sc.close();
            }
        }



















