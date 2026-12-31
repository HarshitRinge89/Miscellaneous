import java.util.Scanner;

public class Deque {
    final int size=5;
    int arr[]=new int[size];
    int front,rear;
    Deque(){
        front=-1;
        rear=-1;
    }
    public void Enqueue(boolean fr,int data){
        if(fr){
            if(front==0){
                System.out.println("Queue is Full at front!");
            }
            else if(front==-1){
                front=rear=0;
                arr[front]=data;
            }
            else{
                front--;
                arr[front]=data;
            }
        }
        else{
            if(rear==size-1){
                System.out.println("Queue is full!");
            }
            else if(front==-1){
                front=rear=0;
                arr[rear]=data;
            }
            else{
                rear++;
                arr[rear]=data;
            }
        }
        System.out.println("Data Inserted!");
    }
    public void Dequeue(boolean fr,int data){
        if(fr){
            if(front==-1){
                System.out.println("Queue is Empty!");
            }
            else front++;
        }
        else{
            if(front==-1 || front>rear){
                System.out.println("Queue is Empty!");
            }
            else rear--;
        }
        if(front>rear){
            front=rear=-1;
        }
        System.out.println("Dequed successfully!");
    }
    public void Display(){
        if(front==-1){
            System.out.println("Queue is Empty!");
        }
        else{
            System.out.println("The Deque : ");
            for(int i=front;i<=rear;i++){
                System.out.print(arr[i]+" ");
            }
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Deque dq = new Deque();
        int choice = 0;
        do{
            System.out.println("\nMenu\n"+"1. Enqueue\n"+"2. Dequeue\n");
            System.out.println("3. Display\n"+"4. Exit\n"+"Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1:
                    System.out.println("Enter the data: ");
                    int data=sc.nextInt();
                    System.out.println("Enter the end to enque\n1.front\n2.rear");
                    int x=sc.nextInt();
                    if(x==1) dq.Enqueue(true, data);
                    else dq.Enqueue(false, data);
                    break;
                case 2:
                    System.out.println("Enter target: ");
                    int target=sc.nextInt();
                    System.out.println("Enter the end to enque\n1.front\n2.rear");
                    int y=sc.nextInt();
                    if(y==1) dq.Dequeue(true, target);
                    else dq.Dequeue(false, target);
                    break;
                case 3:
                    dq.Display();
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
