import java.util.Scanner;

public class Ex2_PositiveNegativeZero {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        switch (Integer.signum(number)) {
            case 1:
                System.out.println("Positive");
                break;
            case -1:
                System.out.println("Negative");
                break;
            default:
                System.out.println("Zero");
        }
    }
}
