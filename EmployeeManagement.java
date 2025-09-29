class Employee {
    protected String name;
    protected int age;
    protected double salary;

    public Employee(String name, int age) {
        this.name = name;
        this.age = age;
        this.salary = 0;
    }

    public double calculateSalary() {
        return salary;
    }

    public void displayInfo() {
        System.out.println("Tên: " + name);
        System.out.println("Tuổi: " + age);
        System.out.println("Lương: " + calculateSalary());
        System.out.println("----------------------------");
    }
}

class OfficeEmployee extends Employee {
    private int workingDays;
    private static final double DAILY_SALARY = 100; 
    public OfficeEmployee(String name, int age, int workingDays) {
        super(name, age);
        this.workingDays = workingDays;
    }

    @Override
    public double calculateSalary() {
        salary = workingDays * DAILY_SALARY;
        return salary;
    }
}

class TechnicalEmployee extends Employee {
    private int workingHours;
    private double hourlyRate;

    public TechnicalEmployee(String name, int age, int workingHours, double hourlyRate) {
        super(name, age);
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        salary = workingHours * hourlyRate;
        return salary;
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {
        OfficeEmployee officeEmp = new OfficeEmployee("Nguyen Van A", 30, 22);

        TechnicalEmployee techEmp = new TechnicalEmployee("Tran Thi B", 28, 160, 15);

        System.out.println("=== Thông tin nhân viên văn phòng ===");
        officeEmp.displayInfo();

        System.out.println("=== Thông tin nhân viên kỹ thuật ===");
        techEmp.displayInfo();
    }
}