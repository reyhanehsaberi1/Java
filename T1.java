import java.util.Scanner;

public class P1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int c_32=0;
        int c_16=0;
        int c_8=0;
        int c_1=0;
        int n=input.nextInt();
        if(n>=32){
           c_32= n/32;
           n=n%32;
            }
        else if(n>=16){
            c_16= n/16;
            n=n%16;
        }
        else if(n>=8){
            c_8= n/8;
            n=n%8;
        }
        else{
            c_1= n;
        }
        System.out.println("c_32= "+c_32);
        System.out.println("c_16= "+c_16);
        System.out.println("c_8= "+c_8);
        System.out.println("c_1= "+c_1);
    }
}
