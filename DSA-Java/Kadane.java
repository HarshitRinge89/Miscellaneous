import java.util.*;
public class Kadane {
    public int maximumSumSubArray(int[] nums){
        int dp[] = new int[nums.length];
        dp[0]=nums[0];
        int max=nums[0];
        for(int i=1;i<nums.length;i++){
            dp[i]=Math.max(dp[i-1]+nums[i],nums[i]);
            max=Math.max(max,dp[i]);
        }
        return max;
    }
    public int maximumProductSubArray(int [] nums){
        // using Kadane modified 
        int maxSoFar=nums[0];
        int minSoFar=nums[0];
        int result=nums[0];
        for(int i=1;i<nums.length;i++){
            int curr=nums[i];
            if(curr<0){
                int temp=maxSoFar;
                maxSoFar=minSoFar;
                minSoFar=temp;
            }
            maxSoFar=Math.max(curr,maxSoFar*nums[i]);
            minSoFar=Math.min(curr,minSoFar*nums[i]);
            result=Math.max(result,maxSoFar);
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Kadane kd = new Kadane();
        int nums[]={2, 3, 5, -2, 7, -4};
        int choice = 0;
        do{
            System.out.println("\nMenu\n"+"1. Find Max Sum of Subarray\n"+"2. Find Max Product of Subarray\n");
            System.out.println("3. Exit\n"+"Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    kd.maximumSumSubArray(nums);
                    break;
                case 2:
                    kd.maximumProductSubArray(nums);
                    break;
                case 3:
                    System.out.println("Menu exited successfully!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        while(choice!=3);
        sc.close();
    }
}