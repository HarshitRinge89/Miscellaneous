import java.util.*;
import java.util.Stack;

public class monotonicStack{
    public void nextGreaterElement(int[] arr){
        Stack<Integer> stk = new Stack<>();
        int n=arr.length;
        int [] ans= new int[n];
        for(int i=2*n-1;i>=0;i--){
            int curr=arr[i%n];
            while(!stk.isEmpty() && stk.peek()<=curr){
                stk.pop();
            }
            if(i<n){
                if(stk.isEmpty()){
                    ans[i]=-1;
                }
                else{
                    ans[i]=stk.peek();
                }
            }
            stk.push(i);
        }
        System.out.println("The Next Greater Elements for each index:");
        System.out.println("[");
        for(int i:ans){
            System.out.print(i +",");
        }
        System.out.print("]");
    }
    public void previousSmallerElement(int [] arr){
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        monotonicStack mst = new monotonicStack();
        int choice = 0;
        int nums[] = {5,4,3,2,1};
        do{
            System.out.println("\nMenu\n"+"1. Next Greater Element\n"+"2. Exit");
            System.out.println("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    mst.nextGreaterElement(nums);
                    break;
                case 2:
                    System.out.println("Menu exited successfully!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        while(choice!=2);
        sc.close();
    }
}