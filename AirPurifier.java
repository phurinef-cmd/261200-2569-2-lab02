public class AirPurifier {

    //Class variable (ใช้ร่วมกันทุกเครื่อง)
    private static int count = 0;   // นับจำนวนเครื่องที่ถูกสร้าง

    //Instance variables (แต่ละเครื่องมีของตัวเอง)
    private boolean isOn;       // เปิดอยู่หรือไม่
    private int fanSpeed;       // ความเร็วพัดลม 1-3
    private int filterLife;     // อายุไส้กรองที่เหลือ (%)

    //Constructor: ทำงานตอนสร้างเครื่องใหม่
    public AirPurifier() {
        isOn = false;
        fanSpeed = 1;
        filterLife = 100;
        count++;                // สร้างเครื่องใหม่ บวกตัวนับ 1
    }

    //Instance methods
    public void turnOn() {
        isOn = true;
    }

    public void turnOff() {
        isOn = false;
    }

    // ตั้งความเร็ว 1-3 เท่านั้น และต้องเปิดเครื่องอยู่
    // สำเร็จคืน true, ไม่สำเร็จคืน false
    public boolean setFanSpeed(int speed) {
        if (isOn && speed >= 1 && speed <= 3) {
            fanSpeed = speed;
            return true;
        }
        return false;
    }

    // ใช้งานกี่ชั่วโมง ไส้กรองลดลงตามชั่วโมง x ความเร็ว
    // (ต้องเปิดเครื่องอยู่ และชั่วโมงต้องมากกว่า 0)
    public void use(int hours) {
        if (isOn && hours > 0) {
            filterLife = filterLife - (hours * fanSpeed);
            if (filterLife < 0) {
                filterLife = 0;
            }
        }
    }

    public int getFilterLife() {
        return filterLife;
    }

    @Override
    public String toString() {
        String status;
        if (isOn) {
            status = "ON";
        } else {
            status = "OFF";
        }
        return status + ", speed=" + fanSpeed + ", filter=" + filterLife + "%";
    }

    // ===== Class method (เรียกผ่านชื่อคลาสได้เลย) =====
    public static int getCount() {
        return count;
    }
}
