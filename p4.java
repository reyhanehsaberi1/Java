import java.util.Scanner;
public class p4 {
    public static void main(String[] args) {
        int k = 2;
        long a = 1;
        long b = 2;
        long c = 0;
        while(k<50){
            c=a+b;
            a=b;
            b=c;
            k++;
            System.out.println(c);


        }
    }}
