import java.util.Scanner;

public class Ex9_Reversal {
    static long reverse(int number) {
        long reversed = 0;
        for (int rest = number; rest != 0; rest /= 10) {
            reversed = reversed * 10 + rest % 10;
        }
        return reversed;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        System.out.println(reverse(number) + " is the reversed number.");
    }
}
