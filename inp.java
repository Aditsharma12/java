
import java.util.Scanner;

public class inp {
    public static void main(String arg[])
    {
        Scanner sc=new Scanner(System.in);
        int n1,n2,n3;
        int gr=0;
        System.out.println("Enter no1");
        n1=sc.nextInt();
        System.out.println("Enter no2");
        n2=sc.nextInt();
        System.out.println("Enter no3");
        n3=sc.nextInt();
        if(n1>=n2&&n1>=n3)
        {
            gr=n1;
        }
        if(n2>=n1&&n2>=n3)
        {
            gr=n2;
        }
        if(n3>=n1&&n3>=n2)
        {
            gr=n3;
        }
        System.out.println("the great no is"+ gr );
    }
}
