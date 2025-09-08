
import java.util.Arrays;
import java.util.Scanner;

public class lag {
    public static void main(String arg[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter length ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        int smallest=arr[0];
        int largest=arr[n-1];
        System.out.println("the smallest is"+ smallest );
        System.out.println("the largest is"+largest);
        sc.close();
    }
}
