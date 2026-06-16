import java.util.Scanner;
class Node{
    int data;
    Node left;
    Node right;
    public Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
    }
}

class BST
{
    public Node insert(Node root,int newdata)
    {
        Node newNode= new Node(newdata)
        if(root==null)
        {
            root = newNode;
        }
        if(newdata < root.data)
        {
            root.left=insert(root.left,newdata);
        }
        if(newdata > root.data)
        {
            root.right=insert(root.right,newdata);
        }


        public void inOrder(Node root)
        {
            if(root==null)
            return ;
            else{
                inOrder(root.left);
                System.out.println(root.data);
                inOrder(root.right);
            }
        }
    }

        public static void main(String args[])
        {
            Node root=null;

            Scanner sc = new Scanner(System.in);

            BST root = new BST();

            int n=sc.nextInt();
            root=root.insert();
        }
}