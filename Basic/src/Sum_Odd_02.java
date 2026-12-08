import java.util.Scanner;

public class Sum_Odd_02 {
    static void main(String[] args) {
        System.out.println(" Hello World ");

        Scanner scan = new Scanner(System.in);
        System.out.println(" Enter The No till sum : ");
        int n = scan.nextInt();
        int sum = 0;
        for (int i = 0; i <= n; i += 2) {
            sum = sum + i;
        }
        System.out.println(sum);
    }
}
