import java.util.Scanner;
class vote
{
    public static void main (String args[]){
        int age;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age :");
        age=sc.nextInt();
        String res=(age > 18)?("eligible"):("not eligible");
        System.out.println(res);
        sc.close();
    }
}