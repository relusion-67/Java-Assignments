public class Ex6_Divisible {
    public static void main(String[] args) {
        int count = 0;
        for (int multiple = 5; multiple <= 100; multiple += 5) {
            count++;
        }
        System.out.println("The count of numbers divisible by 5: " + count);
    }
}
