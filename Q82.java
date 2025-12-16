import java.util.Scanner;

public class Q82 {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter n: ");
        int n= input.nextInt();
        int p=1;
        int s=0;
        int r=0;
        while (n>0){
            r=n%2;
            s=s+(r*p);
            p=p*10;
            n=n/2;
        }
        System.out.println(s);
    }
}
