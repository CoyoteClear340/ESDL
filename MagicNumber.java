import java.util.Scanner;

public class MagicNumber {
    public static boolean isMagic(int n) {
        int sum = 0;
        while (n > 9 || sum > 9) {
            if (n == 0) {
                n = sum;
                sum = 0;
            }
            sum += n % 10;
            n /= 10;
        }
        return (sum == 1 || n == 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        if (isMagic(num))
            System.out.println(num + " is a Magic Number");
        else
            System.out.println(num + " is NOT a Magic Number");
    }
}
