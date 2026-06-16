import java.util.Scanner;
class TemperatureConverter
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a temperature in celcius : ");
        double celcius = sc.nextDouble();
        double fareinheit = 9.0/5.0 *celcius + 32;
        System.out.println(fareinheit+"F");
    }
}