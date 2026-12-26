import java.util.Scanner;

public class Ex4_LeapYear {
    static boolean isLeap(int year) {
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year = input.nextInt();
        System.out.println(isLeap(year) ? "Leap year" : "Not a leap year");
    }
}
