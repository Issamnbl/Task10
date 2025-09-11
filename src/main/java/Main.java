

public class Main {


    // Method with variable arguments
    public static int processNumbers(int... numbers) {
        int totalSum = 0;

        for (int num : numbers) {

            // compute cumulative sum from 1 to num
            int cumulative = 0;
            for (int i = 1; i <= num; i++) {
                cumulative += i;
            }

            // print the result for each number
            System.out.println(num + " = " + cumulative);

            // total sum of parameters
            totalSum += num;
        }

        return totalSum;
    }

    public static void main(String[] args) {

        // test example
        int result = processNumbers(9, 7, 10);
        System.out.println("Sum of all parameters = " + result);
    }
}
