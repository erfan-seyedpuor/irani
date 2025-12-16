import java.util.Scanner;

public class Q67 {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        int c=0;
        for (int x =1;x<=100;x++){
            System.out.println("Enter n: ");
            int n1=0;
            int n=input.nextInt();
            n1=n;
            int s=0;
            int p=10;
            int r=0;
            while (n>0){
                r=n%10;
                s=(s*p)+r;
                n=n/10;
            }
            if (s==n1)
                c++;
        }
        System.out.println(c);
    }
}
