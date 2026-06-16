import java.util.Scanner;
class Switchex{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int ch=sc.nextInt();
        switch(ch) {
            case 1:
                System.out.println("one");
                break;
            case 2:
                System.out.println("two");
                break;
            case 3:
                System.out.println("Three");
                break;
            case 4:
                System.out.println("four");
                break;
            default:
                System.out.println("enter between 1 and 4");
        }
    }
}