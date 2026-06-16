class Node
{
    int data;
    Node next;
    public Node(int data){
        this.data=data;
        this.next=null;
    }
}
class SingleLinkedList
{
    Node head = null;
    public void insertAtbegin(int newdata){
        Node newNode=new Node(newdata);
        if(head==null)
        {
            head=newNode;
        }
        else{
            newNode.next=head;
            head=newNode;
        }
    }

    public void display(){
        if(head==null){
            System.out.println("Empty ll");
        }
            else{
                Node temp = head;
                while(temp!=null){
                    System.out.println(temp.data);
                    temp = temp.next;
                }
        }
    } 
    public static void main(String args[])
    {
        SingleLinkedList sll = new SingleLinkedList();
        sll.insertAtbegin(10);
        sll.insertAtbegin(20);
        sll.insertAtbegin(30);
        sll.insertAtbegin(40);
        sll.insertAtbegin(50);
        sll.display();
    }
}