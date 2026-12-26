import java.util.Scanner;

public class Ex11_Calculator {
    private static final String[] OPERATIONS = {
        "Addition", "Subtraction", "Multiplication", "Division"
    };

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        for (int i = 0; i < OPERATIONS.length; i++) {
            System.out.println((i + 1) + ". " + OPERATIONS[i]);
        }
        System.out.print("Enter your choice (1-4): ");
        int choice = input.nextInt();
        if (choice < 1 || choice > OPERATIONS.length) {
            System.out.println("Invalid choice.");
            return;
        }

        System.out.print("Enter first value: ");
        double first = input.nextDouble();
        System.out.print("Enter second value: ");
        double second = input.nextDouble();

        if (choice == 4 && second == 0) {
            System.out.println("Cannot divide by zero.");
            return;
        }
        System.out.println("Result: " + calculate(choice, first, second));
    }

    static double calculate(int choice, double a, double b) {
        switch (choice) {
            case 1: return a + b;
            case 2: return a - b;
            case 3: return a * b;
            default: return a / b;
        }
    }
}
