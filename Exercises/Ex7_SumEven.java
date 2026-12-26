import java.util.Scanner;

public class Ex7_SumEven {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Upto what number should the program run? ");
        int limit = input.nextInt();

        long sum = 0;
        for (long even = 2; even <= limit; even += 2) {
            sum += even;
        }
        System.out.println("The sum of even numbers upto " + limit + " from 1 is " + sum);
    }
}
