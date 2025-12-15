import java.util.Scanner;
public class p5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int s = 1;
        while (n > 0) {
            s = (n % 10) * s;
            n = n / 10;
        }
        System.out.print(s);
    }
}