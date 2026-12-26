import java.util.Scanner;

public class Ex10_Palindrome {
    static boolean isPalindrome(int number) {
        if (number < 0) {
            return false;
        }
        String digits = Integer.toString(number);
        for (int left = 0, right = digits.length() - 1; left < right; left++, right--) {
            if (digits.charAt(left) != digits.charAt(right)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        String verdict = isPalindrome(number) ? " is" : " isn't";
        System.out.println(number + verdict + " a palindrome.");
    }
}
