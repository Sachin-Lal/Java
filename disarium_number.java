import java.util.Scanner;
public class disarium_number {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n,i,k,s=0,c=0;
        System.out.print("Enter a Number:");
        n=in.nextInt();
        k=n;
        while(k>0)
        {
            c++;
            k/=10;
        }
        k=n;
        for(i=c;k>0;i--)
        {
            s+=Math.pow(k%10, i);
            k/=10;
        }
        if(s==n)
        {
            System.out.print("It is a Disarium Number.");
        }
        else
        {
            System.out.print("It is NOT a Disarium Number.");
        }
    }
    
}
