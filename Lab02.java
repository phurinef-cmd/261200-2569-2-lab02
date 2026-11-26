public class Lab02 {
    public static void main(String[] args) {
        //ทดสอบ class variable / class method (ข้อ 5)
        System.out.println("Total purifiers: " + AirPurifier.getCount());

        AirPurifier a = new AirPurifier();
        AirPurifier b = new AirPurifier();
        System.out.println("Total purifiers: " + AirPurifier.getCount());

        //ทดสอบ instance variables / methods (ข้อ 4)
        System.out.println("a: " + a);


        System.out.println("setFanSpeed(2) while OFF: " + a.setFanSpeed(2));

        a.turnOn();
        System.out.println("setFanSpeed(2) while ON: " + a.setFanSpeed(2));
        System.out.println("setFanSpeed(9) invalid: " + a.setFanSpeed(9));

        a.use(10);
        System.out.println("a after 10 hours: " + a);


        System.out.println("b: " + b);

        a.turnOff();
        a.use(5);
        System.out.println("a used while OFF: " + a.getFilterLife());

        a.turnOn();
        a.use(-5);
        System.out.println("a used -5 hours: " + a.getFilterLife());

        a.use(1000);
        System.out.println("a after 1000 hours: " + a.getFilterLife());

        AirPurifier c = new AirPurifier();
        System.out.println("Total purifiers: " + AirPurifier.getCount());
    }
}
