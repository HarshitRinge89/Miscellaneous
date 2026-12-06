import java.util.Scanner;
class Item{
    int weight;
    int value;
    double ratio;
    Item(int weight,int value){
        this.weight=weight;
        this.value=value;
        this.ratio=(double)value/weight;
    }
}
public class knapsack{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        knapsack kp = new knapsack();
        System.out.println("Enter the number of items: ");
        int items=sc.nextInt();
        System.out.println("Enter the max Capacity:");
        int capacity=sc.nextInt();
        Item [] arr = new Item[items];
        for(int i=0;i<items;i++){
            System.out.print("Enter the value " +i+": ");
            int v=sc.nextInt();
            System.out.println("Weight must be positive");
            System.out.println("Enter the weight "+i+": ");
            int w=sc.nextInt();
            arr[i]=new Item(w, v);
        }
        System.out.println("The Maximum Profit:"+ kp.fractionalKnapSack(arr,capacity));
        sc.close();
    }
    public double fractionalKnapSack(Item[] arr,int capacity){
        double profit=0.0;
        mergeSort(arr,0,arr.length-1);
        for(int i=arr.length-1;i>=0;i--){
            if(arr[i].weight<=capacity){
                profit+=arr[i].value;
                capacity-=arr[i].weight;
            }
            else {
                profit+=arr[i].ratio*capacity;
                capacity=0;
                break;
            }
        }
        return profit;
    }
    public void mergeSort(Item[]arr,int left,int right){
        if(left>=right){
            return;
        }
        knapsack kp = new knapsack();
        int mid=left+(right-left)/2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid+1, right);
        kp.merge(arr,left,mid,right);
    }
    public void merge(Item[]arr,int left,int mid,int right){
        Item larr[] =new Item[mid-left+1];
        Item rarr[]=new Item[right-mid];
        for(int i=left;i<=mid;i++){
            larr[i-left]=arr[i];
        }
        for(int i=mid+1;i<=right;i++){
            rarr[i-(mid+1)]=arr[i];
        }
        int i=0,j=0;int k=left;
        while(i<larr.length && j<rarr.length){
            if(larr[i].ratio<=rarr[j].ratio){
                arr[k]=larr[i++];
            }
            else{
                arr[k]=rarr[j++];
            }
            k++;
        }
        while(i<larr.length){
            arr[k++]=larr[i++];
        }
        while(j<rarr.length){
            arr[k++]=rarr[j++];
        }
    }
}