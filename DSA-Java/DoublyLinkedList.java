import java.util.Scanner;

class ListNode{
    int val;
    ListNode next;
    ListNode prev;
    ListNode(int data){
        this.val=data;
        this.next=null;
        this.prev=null;
    }
}
public class DoublyLinkedList {
    static Scanner sc = new Scanner(System.in);
    ListNode left;
    ListNode right;
    DoublyLinkedList(){
        this.left =new ListNode(0);
        this.right=new ListNode(0);
        this.left.next=right;
        this.right.prev=left;
    }
    private void insert(int data){
        System.out.println("Select the end to insert New Node: \n1. Head\n2. Tail\n3. At an index");
        int choice= sc.nextInt();
        if(choice==1){
            insertAtHead(data);
            return;
        }
        else if(choice==2){
            insertAtTail(data);
            return;
        }
        else if(choice==3){
            System.out.println("Enter Index:");
            int idx=sc.nextInt();
            insertAtIndex(idx,data);
            return;
        }
        else{
            System.out.println("Invalid Choice!");
            return;
        }
    }
    private void insertAtHead(int data){
        ListNode newHead =new ListNode(data);
        ListNode oldHead= left.next;
        left.next=newHead;
        newHead.next=oldHead;
        oldHead.prev=newHead;
        newHead.prev=left;
        System.out.println("Node inserted Successfully!");
    }
    private void insertAtTail(int data){
        ListNode newTail = new ListNode(data);
        ListNode oldTail = right.prev;
        right.prev=newTail;
        newTail.next=right;
        oldTail.next=newTail;
        newTail.prev=oldTail;
        System.out.println("Node inserted Successfully!");
    }
    private void insertAtIndex(int idx,int data){
        if(idx<0){
            System.out.println("How can index be negative?");
            return;
        }
        ListNode curr =left.next;
        while(curr!=right && idx>0){
            curr=curr.next;
            idx--;
        }
        if(idx==0){
            ListNode newTail=new ListNode(data);
            ListNode oldTail =curr.prev;
            curr.prev=newTail;
            newTail.next=curr;
            newTail.prev=oldTail;
            oldTail.next=newTail;
        }
        System.out.println("Node inserted Successfully!");
    }
    private void Traversal(){
        if(left==null || right==null){
            System.out.println("List is Empty!");
            return;
        }
        ListNode curr = left.next;
        System.out.println("Elements are:");
        while(curr!=right){
            System.out.print(curr.val + " ");
            curr=curr.next;
        }
    }
    private void delete(){
        System.out.println("Select the end to delete the Node: \n1. Head\n2. Tail\n3. At an Index");
        int choice =sc.nextInt();
        if(choice==1){
            deleteAtHead();
            return;
        }
        else if(choice ==2){
            deleteAtTail();
            return;
        }
        else if(choice ==3){
            System.out.println("Enter the index:");
            int idx=sc.nextInt();
            deleteAtIndex(idx);
            return;
        }
        else{
            System.out.println("Invalid Choice!");
            return;
        }
    }
    private void deleteAtHead(){
        if(left ==null){
            System.out.println("List is Empty!");
            return;
        }
        ListNode newHead=left.next.next;
        left.next=newHead;
        newHead.prev=left;
        System.out.println("Node deleted Successfully!");
    }
    private void deleteAtTail(){
        if(right==null){
            System.out.println("List is Empty!");
            return;
        }
        ListNode newTail=right.prev.prev;
        right.prev=newTail;
        newTail.next=right;
        System.out.println("Node deleted Successfully!");
    }
    private void deleteAtIndex(int idx){
        if(idx<0){
            System.out.println("How can index be negative?");
            return;
        }
        ListNode curr =left.next;
        while(curr!=right && idx>0){
            curr=curr.next;
            idx--;
        }
        if(idx==0){
            ListNode currNext =curr.next;
            ListNode currPrev =curr.prev;
            currNext.prev=currPrev;
            currPrev.next=currNext;
        }
        System.out.println("Node deleted Successfully!");
    }
    public static void main(String[] args){
        int ch,data;
        DoublyLinkedList dll = new DoublyLinkedList();
        do{
            System.out.println("Menu:");
            System.out.println("1. Insertion\n2. Deletion\n3. Traversal\n4. Exit\nEnter your choice:");
            ch=sc.nextInt();
            switch(ch){
                case 1: System.out.println("Enter the value to be inserted: ");
                data=sc.nextInt(); dll.insert(data);break;
                case 2: dll.delete();break;
                case 3: dll.Traversal();break;
                case 4: System.out.println("Menu Exited!");break;
                default:System.out.println("Invalid Choice!");
            }
        }
        while(ch!=4);
        sc.close();
    }
}