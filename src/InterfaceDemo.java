import java.util.Scanner;


interface Employee {
    void getDetails();
}
interface Manageri extends Employee {
    void getDeptDetails();
}

class Head implements Manageri {

    int empId;
    String empName;
    int deptId;
    String deptName;

    public void getDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter employee id - ");
        empId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter employee name - ");
        empName = sc.nextLine();
    }

    public void getDeptDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter department id - ");
        deptId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter department name - ");
        deptName = sc.nextLine();
    }

    void display() {
        System.out.println("Employee id - " + empId);
        System.out.println("Employee name - " + empName);
        System.out.println("Department id - " + deptId);
        System.out.println("Department name - " + deptName);
    }
}
public class InterfaceDemo {
    public static void main(String[] args) {

        Head obj = new Head();

        obj.getDetails();
        obj.getDeptDetails();
        obj.display();
    }
}
