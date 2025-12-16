import java.util.Scanner;

public class Q75 {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        for (int i=1;i<=7;i++)
            for (int j=1;j<=7;j++){
                int x=j*i;
                int p=1;
                int s=0;
                int r=0;
                while (x>0){
                    r=x%8;
                    s=s+(r*p);
                    p=p*10;
                    x=x/8;
                }
                System.out.print(s+"  ");
            }




    }
}
