import java.util.Scanner;

public class Q41 {
    public static void main(String[] args){
        Scanner input= new Scanner(System.in);
        System.out.println("1");
        System.out.println("1");
        int a=1;
        int b=1;
        int c=0;
        int s=2;
        while (s<50){
            c=a+b;
            System.out.println(c);
            s=s+1;
            a=b;
            b=c;

        }
    }
}
