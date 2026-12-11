import java.util.Scanner;
public class Harshad_Number {
    public static void main(String args[])
    {
        Scanner in = new Scanner(System.in);
        int n,k,s=0;
        System.out.print("Enter a Number:");
        n=in.nextInt();
        k=n;
        while(k>0)
        {
            s+=k%10;
            k/=10;
        }
        if(n%s==0)
        {
            System.out.print("It is a Harshad Number.");
        }
        else
        {
            System.out.print("It is NOT a Harshad Number.");
        }
    }
}
