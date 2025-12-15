import java.util.Scanner;
public class p8 {
    public static void main(String[] args) {
        int n=0;
        for (int x = 1; x <= 7; x++) {
            for (int y = 1; y <= 7; y++) {
                n = x * y;
                int s=0;
                int p=1;
                while(n>0) {
                    s = s + p * (n % 8);
                    n = n / 8;
                    p = p * 10;
                }
                System.out.println(s);
            }
        }
    }
}