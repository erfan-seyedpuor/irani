import java.util.Scanner;

public class Q59 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
       System.out.println("Enter n : ");
        int n = input.nextInt();
        int p = 2;
        while (n>0){
            int k = 0;
            while (n%p==0){
                k++;
                n=n/p;
            }
            if (k>0)
                System.out.print(p+"^"+k+"*");
            p++;
            if (n==0)
                break;

        }
    }
}
