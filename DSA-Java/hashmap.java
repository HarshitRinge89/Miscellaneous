import java.util.Scanner;
class Node{
    Node next;
    int key;int val;
    Node(int key,int val){
        this.key=key;
        this.val=val;
        this.next=null;
    }
}
public class hashmap {
    Node[] map;
    public hashmap(){
        map=new Node[1000];
        for(int i=0;i<1000;i++){
            map[i]=new Node(-1,-1);
        }
    }
    public void put(int key,int value){
        int hash=hash(key);
        Node curr=map[hash];
        while(curr.next!=null){
            if(curr.next!=null){
                if(curr.next.val==key){
                    curr.next.val=value;
                    return;
                }
            }
            curr=curr.next;
        }
        curr.next=new Node(key,value);
        System.out.println("Pair added to Hashmap!!");
    }
    public int get(int key){
        int hash=hash(key);
        Node curr=map[hash];
        while(curr!=null){
            if(curr.key==key){
                return curr.val;
            }
            curr=curr.next;
        }
        return -1;
    }
    public void remove(int key){
        int hash=hash(key);
        Node curr=map[hash];
        while(curr.next!=null){
            if(curr.next.key==key){
                curr.next=curr.next.next;
                return;
            }
        }
        System.out.println("Element deleted Succesfully!");
    }
    public boolean containsKey(int key){
        int hash=hash(key);
        Node curr=map[hash];
        while(curr.next!=null){
            if(curr.next.key==key){
                return true;
            }
        }
        return false;
    }
    public int hash(int key){
        int leftShifted=key<<1;
        int intermediate=21*leftShifted+7;
        return intermediate>>1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        hashmap hm = new hashmap();
        int choice = 0;
        do{
            System.out.println("\nMenu\n"+"1. Insert a Key-value pair\n"+"2. Get value for a key\n");
            System.out.println("3. Remove a key\n"+"4. Contains a key\n"+"5. Exit\n"+"Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    System.out.print("Enter the key: ");
                    int key = sc.nextInt();
                    System.out.print("Enter the value: ");
                    int value=sc.nextInt();
                    hm.put(key,value);
                    break;
                case 2:
                    System.out.print("Enter the key to search: ");
                    int y=sc.nextInt();
                    System.out.println("The Value for "+y+" is: "+hm.get(y));
                    break;
                case 3:
                    System.out.print("Enter the key to be removed: ");
                    int z=sc.nextInt();
                    hm.remove(z);
                    break;
                case 4:
                    System.out.println("Enter the key to be checked: ");
                    int x=sc.nextInt();
                    if(hm.containsKey(x)){
                        System.out.println("The HashMap contains the pair"+x+"-"+hm.get(x));
                    }
                    else{
                        System.out.println("The HashMap does not contain "+x);
                    }
                    break;
                case 5:
                    System.out.println("Menu exited successfully!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        while(choice!=5);
        sc.close();
    }    
}
