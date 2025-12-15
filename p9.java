import java.util.Scanner;
public class p9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int p = 1;
        int s = 0;
        while (n > 0) {
            if (n % 10 != 0) {
                s = s + (n % 10) * p;
                p = p * 10;
            }
            n = n / 10;
        }
                System.out.print(s);
    }
}