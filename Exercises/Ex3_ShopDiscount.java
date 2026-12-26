import java.util.Scanner;

public class Ex3_ShopDiscount {
    private static final double DISCOUNT_THRESHOLD = 1000;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter total bill: ");
        double bill = input.nextDouble();
        boolean qualifies = bill > DISCOUNT_THRESHOLD;
        System.out.println(qualifies ? "Discount applicable" : "Not Applicable");
    }
}
