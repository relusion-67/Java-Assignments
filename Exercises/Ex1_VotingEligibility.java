import java.util.Scanner;

public class Ex1_VotingEligibility {
    private static final int VOTING_AGE = 18;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = input.nextInt();
        System.out.println(age < VOTING_AGE ? "Not Eligible" : "Eligible");
    }
}
