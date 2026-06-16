class Electronics
{
    public void turnOn(){
        System.out.println("Devices turned on");
    }
}

class Smartphone extends Electronics{
    public void takeSelfi(){
        System.out.println("pictured by hemanth");

    }
}

class SingleInheritanceExample
{
    public static void main(String args[])
    {
        Smartphone iphone = new Smartphone();
        iphone.turnOn();
        iphone.takeSelfi();

        Electronics e = new Electronics();
        e.turnOn();
    }
}