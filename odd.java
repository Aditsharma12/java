
import java.util.Scanner;

public class odd {
    public static void main(String arg[])
    {
        int sum=0;
        Scanner sc=new Scanner(System.in);
        for(int i=1;i<100;i=i+2)
        {
            sum=sum +i;
        }
        System.out.println("the sum is"+ sum );
        sc.close();
    }
}
