import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number(upto): ");
        int n =sc.nextInt();
        fibonacci fb = new fibonacci();
        fb.generator(n);
        sc.close();
    }
    public void generator(int n){
        int dp[]=new int[n];
        fibonacci f = new fibonacci();
        dp[0]=0;dp[1]=1;
        for(int i=2;i<n;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }
        f.printer(n,dp);
    }
    public void printer(int n,int[] dp){
        for(int i=0;i<n;i++){
            System.out.print(dp[i] + ",");
        }
    }
}
