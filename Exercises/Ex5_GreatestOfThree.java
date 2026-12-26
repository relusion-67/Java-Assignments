import java.util.Scanner;

public class Ex5_GreatestOfThree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int largest = Integer.MIN_VALUE;

        for (int i = 0; i < 3; i++) {
            System.out.print("Enter a number: ");
            largest = Math.max(largest, input.nextInt());
        }
        System.out.println(largest + " is the largest.");
    }
}
