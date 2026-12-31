import java.util.*;
public class Backtracking {

    private void permuteBacktrack(List<List<Integer>> ans,List<Integer> list,int[] nums){
        for(int num:nums){
            if(list.size()==nums.length){
                ans.add(list);
                return;
            }
            if(!list.contains(num)) continue;
            list.add(num);
            permuteBacktrack(ans, list, nums);
            list.remove(list.size()-1);
        }
    }
    public List<List<Integer>> permute(int[] nums){
        List<List<Integer>> ans = new ArrayList<>();
        permuteBacktrack(ans,new ArrayList<>(),nums);
        return ans;
    }
    private void combinateBacktrack(int start,List<Integer> comb,List<List<Integer>>ans,int n,int k){
        if(comb.size()==k){
            ans.add(new ArrayList<>(comb));
            return;
        }
        for(int i=start;i<=n;i++){
            comb.add(i);
            combinateBacktrack(i+1, comb, ans, n, k);
            comb.remove(comb.size()-1);
        }
    }
    public List<List<Integer>> combine(int n,int k){
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> comb =new ArrayList<>();
        combinateBacktrack(1,comb,ans,n,k);
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Backtracking bt = new Backtracking();
        int choice = 0;
        int arr[] = {5,4,3,2,1};
        do{
            System.out.println("\nMenu\n"+"1. Permute an Array\n"+"2. Combinate two numbers\n");
            System.out.println("3. Exit\n"+"Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    bt.permute(arr);
                    break;
                case 2:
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