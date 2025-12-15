import java.util.Scanner;
public class p3 {
    public static void main(String[] args) {
        int k = 0;
        int x = 1;
        while (k < 50) {
            int c = 0;
            for (int y = 1; y <= x; y++)
                if (x%y == 0)
                    c++;
            if (c == 2)
                k++;
            x++;
        }
        System.out.print(x-1);
    }
}