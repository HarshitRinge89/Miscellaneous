import java.util.Scanner;
class Node{
    int data;
    Node next;
}
public class LinkedList{
    static Scanner sc = new Scanner(System.in);
    Node head;
    public void insert(int data){
        Node node = new Node();        
        node.data = data;
        node.next = null;
        if (head == null){head = node;}
        else{
            Node n =head;
            while (n.next != null){
                n =n.next;   
            }
            n.next=node;
        }
        System.out.println("Data inserted Successfully!");
    }
    public void show(){
        Node node = head;
        System.out.println("Elements are:");
        while (node!= null) {
            System.out.print(node.data);
            node = node.next;
        }
    }
    public void delete(int data){
        Node curr = head;
        while(curr.next != null){
            if(curr.next.data==data){
                curr.next=curr.next.next;
            }
            curr = curr.next;
        }
        System.out.println("Data Node deleted Successfully!");
    }
    public static void main(String[] args){
        int ch,data;
        LinkedList ll = new LinkedList();
        do{
            System.out.println("Menu:");
            System.out.println("1. Insertion\n2. Deletion\n3. Traversal\n4. Exit\nEnter your choice:");
            ch=sc.nextInt();
            switch(ch){
                case 1: System.out.println("Enter the value to be inserted: ");
                data=sc.nextInt(); ll.insert(data);break;
                case 2: System.out.println("Enter the data to be deleted: ");
                data=sc.nextInt(); ll.delete(data);break;
                case 3: ll.show();break;
                case 4: System.out.println("Menu Exited!");break;
                default:System.out.println("Invalid Choice!");
            }
        }
        while(ch!=4);
        sc.close();   
    }
}