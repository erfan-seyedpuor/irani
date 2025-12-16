import java.util.Scanner;

public class Q81 {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter n: ");
        int n=input.nextInt();
        int r=0;
        int s=0;
        int p=1;
        while (n>0){
            r=n%10;
           if (r!=0){
               s=s+(r*p);
               p=p*10;
           }
           n=n/10;
        }
        System.out.println(s);
    }
}
