import java.util.Scanner;
class knapsackDP{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of items: ");
        int n=sc.nextInt();
        System.out.println("Enter the capacity:");
        int capacity=sc.nextInt();
        int[] weights= new int[n];
        int[] costs= new int[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter the cost of item " + i + ": ");
            costs[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            System.out.println("Enter the weight of item " + i + ": ");
            weights[i]=sc.nextInt();
        }
        knapsackDP kp = new knapsackDP();
        kp.dynamicP(n, weights,costs, capacity);        
        sc.close();
    }
    public void dynamicP(int n,int[]weights,int[]costs,int capacity){
        int dp[][]=new int[n+1][capacity+1];
        for(int i=1;i<=n;i++){
            for(int j=0;j<=capacity;j++){
                if(weights[i-1]<=j){
                    dp[i][j]=Math.max(dp[i-1][j],
                    costs[i-1]+dp[i-1][j-weights[i-1]]);
                }
                else {
                    dp[i][j]=dp[i-1][j];
                }
            }
        }
        System.out.println("Maximum Profit: "+ dp[n][capacity]);
        System.out.print("\nItems chosen: ");
        int rem=capacity;
        for(int i=n;i>0;i--){
            if(dp[i][rem]!=dp[i-1][rem]){
                System.out.print(i + ",");
                rem-=weights[i-1];
            }
        
        }
    }
}