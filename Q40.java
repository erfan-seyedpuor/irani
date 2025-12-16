import java.util.Scanner;

public class Q40 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int s=0;
        int n = 1;
        while (s<50){
            int c=0;
            for (int x=1;x<=n;x++)
                if (n%x==0)
                    c++;
            if (c==2)
                s++;
            n=n+1;
        }
        System.out.println(n-1);



    }
}
