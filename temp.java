import java.util.Scanner;
class temp{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("temp:?");
        String temperature = sc.next();
        if (temperature.equals("high"))
        {
            System.out.println("NO");
        }
        else if (temperature.equals("medium"))
        {
            System.out.println("cloudy:?");
            boolean cloudy=sc.nextBoolean();
            if(cloudy == true)
            System.out.println("yes");
        }
        else if (temperature.equals("low"))
        {
            System.out.println("Rainy:?");
            boolean rainy=sc.nextBoolean();
            if(rainy == true)
            System.out.println("no");
            else{
                System.out.println("yes");
            }
        }
    }
}