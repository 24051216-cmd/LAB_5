interface Motor {
    int capacity = 5;   // data member (by default public static final)

    void run();
    void consume();
}
class WashingMachine implements Motor {

    public void run() {
        System.out.println("Motor is running...");
    }

    public void consume() {
        System.out.println("Motor is consuming electricity...");
    }

    public void showCapacity() {
        System.out.println("Capacity of the motor is " + capacity + " kg");
    }
}
public class MotorImplement {
    public static void main(String[] args) {

        WashingMachine obj = new WashingMachine();

        obj.run();
        obj.consume();
        obj.showCapacity();   // checking interface data member
    }
}
