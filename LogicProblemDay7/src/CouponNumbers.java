import java.util.Scanner;
import java.util.Random;
public class CouponNumbers {
    public static int generateRandom(int N) {
        Random random = new Random();
        return random.nextInt(N);
    }

    public static int processCoupons(int N) {

        boolean[] coupons = new boolean[N];  // track collected coupons
        int countDistinct = 0;               // how many unique collected
        int totalRandomCount = 0;            // total random numbers generated

        while (countDistinct < N) {

            int randomNumber = generateRandom(N);
            totalRandomCount++;

            if (coupons[randomNumber] == false) {
                coupons[randomNumber] = true;
                countDistinct++;
                System.out.println("Collected Coupon: " + randomNumber);
            }
        }

        return totalRandomCount;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of distinct coupons (N): ");
        int N = sc.nextInt();

        int result = processCoupons(N);

        System.out.println("Total random numbers needed: " + result);

        sc.close();
    }
}
