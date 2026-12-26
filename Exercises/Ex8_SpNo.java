import java.util.Scanner;

public class Ex8_SpNo {
    static int digitSum(int number) {
        if (number == 0) {
            return 0;
        }
        return Math.abs(number % 10) + digitSum(number / 10);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        String verdict = digitSum(number) % 2 == 0 ? " is" : " isn't";
        System.out.println(number + verdict + " a special number.");
    }
}
