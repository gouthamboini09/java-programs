class swapping 
{
    public static void main (String args[]){
        int a= 5, b=7;
        System.out.println("before swapping a is :" +a+ "and b is:"+b);
        a = a+b;
        b = a-b;
        a = a-b;
        System.out.println("After swapping a is :" +a+ "and b is:"+b);

    }
}