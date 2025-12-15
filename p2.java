import java.util.Scanner;
public class p2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int s = 1;
        for (int i = 1; i <= n; i++) {
            s = s * i;
        }
        System.out.print(s);
    }
}
