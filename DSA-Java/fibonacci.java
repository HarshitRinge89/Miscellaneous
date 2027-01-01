import java.util.List;
import java.util.Scanner;

public class fibonacci {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number(upto): ");
        int n =sc.nextInt();
        fibonacci fb = new fibonacci();
        fb.generator(n);
        fb.SieveOfEratosthenes(n);
        sc.close();
    }
    public void generator(int n){
        if(n<=0){
            System.out.println("No Fibbonacci Numbers");
            return;
        }
        int dp[]=new int[n];
        fibonacci f = new fibonacci();
        dp[0]=0;
        if(n>1) dp[1]=1;
        for(int i=2;i<n;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }
        f.printer(n,dp);
    }
    public void printer(int n,int[] dp){
        System.out.println("The Fibbonacci Series: ");
        for(int i=0;i<n;i++){
            System.out.print(dp[i] + ",");
        }
    }
    public void SieveOfEratosthenes(int n){
        if(n<2){
            System.out.println("No prime Numbers");
            return;
        }
        boolean[] isPrime= new boolean[n+1];
        for( int i=2;i<n;i++) isPrime[i]=true;

        for(int i=2;i<=n/i;i++){
            if(isPrime[i]){
                for(int j=i*i;j<=n;j+=i){
                    isPrime[j]=false;
                }
            }
        }
        System.out.println("\nPrime Numbers are: ");
        for(int i=0;i<isPrime.length;i++){
            if(isPrime[i]){
                System.out.print(i +",");
            }
        }
    }
}
