import java.util.Scanner;

public class Q48 {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
       System.out.println("Enter n : ");
        int n=input.nextInt();
       int r = 0;
        int p = 1;
        while (n>0){
            r=n%10;
            p=p*r;
            n=n/10;
        }
        System.out.println(p);
    }

}
