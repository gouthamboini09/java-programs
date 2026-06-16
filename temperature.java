import java.util.Scanner;
class temperature{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter temperature in celcius: ");
        double celsius = sc.nextDouble();
        double fahreinheit = (celsius * 5/9)+32;
        System.out.println("temperature in fahrenheit"+fahreinheit);
    }
}