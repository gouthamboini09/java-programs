import java.util.Scanner;

class Node {
    int data;
    Node next;
    public Node(int data){
        this.data=data;
        this.next=null;
    }
}
public class SingleLinkedList1 {
    Node head=null;
    public void insertAtbegin(int newdata){
        Node newNode=new Node(newdata);
        if(head==null){
            head=newNode;
        }
        else{
            newNode.next=head;
            head=newNode;
        }
    }
    public void insertAtEnd(int newdata){
        Node newNode=new Node(newdata);
        if(head==null){
            head=newNode;
        }
        else{
            Node temp=head;
            while (temp.next!=null) {
                temp=temp.next;
            }
            temp.next=newNode;
        }
    }
    public void display(){
        if(head==null){
            System.out.println("Empty ll");
        }
        else{
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data+"->");
                temp=temp.next;
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        SingleLinkedList1 sll=new SingleLinkedList1();
        System.out.println("enter n:");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            System.out.println("enter data:");
            int newdata=sc.nextInt();
            sll.insertAtbegin(newdata);
        }
        sll.insertAtEnd(500);
        sll.insertAtEnd(600);
        sll.insertAtbegin(1000);
        sll.display();
    }
}