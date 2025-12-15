import java.util.Scanner;
public class p7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int k = 0;
        for (int x = 1; x <= 100; x++) {
            int n = input.nextInt();
            int p = n;
            int s = 0;
            while (n > 0)
            {
                s = (s * 10) + (n % 10);
                n = n / 10;
            }
            if (s == p)
                k++;
            }
            System.out.print(k);

    }
}
