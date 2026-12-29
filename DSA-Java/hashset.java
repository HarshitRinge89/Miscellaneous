import java.util.Scanner;
class ListNode{
    ListNode next;
    int val;
    ListNode(int key){
        this.val=key;
        this.next=null;
    }
}
public class hashset {
    ListNode head;
    public hashset(){
        this.head=null;
    }
    public void add(int key){
        if(head==null){
            head=new ListNode(key);
            return;
        }
        if(!contains(key)){
            ListNode temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=new ListNode(key);
        }
        System.out.println("Element added successfully!");
    }
    public void remove(int key){
        if(head==null){
            System.out.println("The HashSet is already empty!");
        }
        if(head.val==key){
            head=head.next;
        }
        ListNode temp=head;
        while(temp.next!=null){
            if(temp.next.val==key){
                temp.next=temp.next.next;
            }
            else temp=temp.next;
        }
        System.out.println("Element Deleted Successfully!");
    }
    public boolean contains(int key){
        if(head==null) return false;
        if(head.val==key) return true;
        ListNode temp=head;
        while(temp.next!=null){
            if(temp.next.val==key){
                return true;
            }
            else temp=temp.next;
        }
        return false;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        hashset hm = new hashset();
        int choice = 0;
        do{
            System.out.println("\nMenu\n"+"1. Insert new Element\n"+"2. Contains an element\n"+"3. Remove an Element");
            System.out.println("4. Exit\n"+"Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    System.out.print("Enter the element: ");
                    int x = sc.nextInt();
                    hm.add(x);
                    break;
                case 2:
                    System.out.print("Enter the element to search: ");
                    int y=sc.nextInt();
                    if(hm.contains(y)){
                        System.out.println("The HashSet contains the element "+y+": ");
                    }
                    else{
                        System.out.println("The HashSet does not contain the element");
                    }
                    break;
                case 3:
                    System.out.print("Enter the element to be removed: ");
                    int z=sc.nextInt();
                    hm.remove(z);
                    break;
                case 4:
                    System.out.println("Menu exited successfully!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        while(choice!=4);
        sc.close();
    }
}