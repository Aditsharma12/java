import java.util.*;

public class pal_check {
    public static void main(String arg[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter String ");
        String S="",S1="";
        S=sc.next();
        for(int i=0;i<S.length();i++)
        {
            char ch=S.charAt(i);
            S1=ch+S1;
        }
        if(S1.equalsIgnoreCase(S))
        {
            System.out.println("plaindrome");
        }
        else{
            System.out.println("not palindrome");
        }
        System.out.println("rev word "+ S1 );
        //System.out.println("the largest is"+largest);
    }
}
