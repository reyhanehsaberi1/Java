import java.util.Scanner;
public class p1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        int c=0;
        for(int i=1;i<=n;i++) {
            if (n % i == 0) {
                c++;
            }
        }
        if(c==2){
            System.out.print("Yes");
        }
        else if (c!= 2) {
            System.out.print("No");
        }


    }

}
