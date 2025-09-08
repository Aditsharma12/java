import java.util.*;
public class age {
    public static void main(String[] args) {
    String name="";
    int n=0;
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the name");
    name=sc.next();
    System.out.println("enter age");
    n=sc.nextInt();
    if(n>=18)
    {
        System.out.println("you are eligible");
    }
    else{
        System.out.println("not eligible");
    }
    }
}
