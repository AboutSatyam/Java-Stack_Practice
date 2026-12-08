import java.util.Scanner;

public class Sum_Even_03 {
    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println(" Enter The No till sum : ");
        int n = scan.nextInt();
        int sum = 0;
        for (int i = 1; i <= n; i += 1) {
            if (i % 2 == 1) {
                continue; // Skip odd numbers
            } else {
                sum = sum + i;
            }
        }
        System.out.println(sum);
    }
}
