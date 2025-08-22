import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int a = input.nextInt();
        System.out.print("Enter a number: ");
        int b = input.nextInt();

        String maxAB = String.valueOf(findMaximum(a, b));
        System.out.println("Max of " + a + " and " + b + ": " + maxAB);

        System.out.println("Max of 15 and 23: " + findMaximum(15, 23));
        System.out.println("Max of 100 and 50: " + findMaximum(100, 50));
        System.out.println("Max of -5 and -10: " + findMaximum(-5, -10));

    }

    public static int findMaximum(int a, int b) {
        return (a > b) ? a : b;
        // TODO: Use ternary operator to return the maximum
    }
}
