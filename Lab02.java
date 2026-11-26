public class Lab02 {
    public static void main(String[] args) {
        //ทดสอบ class variable / class method (ข้อ 5)
        System.out.println("Total purifiers: " + AirPurifier.getCount());   // 0

        AirPurifier a = new AirPurifier();
        AirPurifier b = new AirPurifier();
        System.out.println("Total purifiers: " + AirPurifier.getCount());   // 2

        //ทดสอบ instance variables / methods (ข้อ 4)
        System.out.println("a: " + a);                                      // OFF, speed=1, filter=100%

        // ตั้งความเร็วตอนปิดเครื่อง ต้องไม่สำเร็จ
        System.out.println("setFanSpeed(2) while OFF: " + a.setFanSpeed(2)); // false

        a.turnOn();
        System.out.println("setFanSpeed(2) while ON: " + a.setFanSpeed(2));  // true
        System.out.println("setFanSpeed(9) invalid: " + a.setFanSpeed(9));   // false

        a.use(10);   // 10 ชั่วโมง x ความเร็ว 2 = ไส้กรองลด 20%
        System.out.println("a after 10 hours: " + a);                       // ON, speed=2, filter=80%

        // เครื่อง b ต้องไม่ได้รับผลกระทบจาก a
        System.out.println("b: " + b);                                      // OFF, speed=1, filter=100%

        a.turnOff();
        a.use(5);    // เครื่องปิดอยู่ ไส้กรองต้องไม่ลด
        System.out.println("a used while OFF: " + a.getFilterLife());       // 80

        a.turnOn();
        a.use(-5);   // ชั่วโมงติดลบ ต้องไม่ทำให้ไส้กรองเพิ่ม
        System.out.println("a used -5 hours: " + a.getFilterLife());        // 80

        a.use(1000); // ใช้เยอะมาก ไส้กรองต้องไม่ต่ำกว่า 0
        System.out.println("a after 1000 hours: " + a.getFilterLife());     // 0

        AirPurifier c = new AirPurifier();
        System.out.println("Total purifiers: " + AirPurifier.getCount());   // 3
    }
}
