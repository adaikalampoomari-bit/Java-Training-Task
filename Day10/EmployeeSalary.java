package Day10;
class Employee {
    private String employeeName;
    private int basic;
    private int hra;
    private int allowance;   b 
    private int deduction;
    public Employee() {
        this.employeeName = "";
        this.basic = 0;
        this.hra = 0;
        this.allowance = 0;
        this.deduction = 0;
    }
    public Employee(String employeeName) {
        this.employeeName = employeeName;
        this.basic = 0;
        this.hra = 0;
        this.allowance = 0;
        this.deduction = 0;
    }
    public Employee(String employeeName, int basic) {
        this.employeeName = employeeName;
        this.basic = basic;
        this.hra = 0;
        this.allowance = 0;
        this.deduction = 0;
    }
    public Employee(String employeeName, int basic, int hra,
                    int allowance, int deduction) {
        this.employeeName = employeeName;
        this.basic = basic;
        this.hra = hra;
        this.allowance = allowance;
        this.deduction = deduction;
    }
    public int netSalary() {
        return basic + hra + allowance - deduction;
    }
    void display() {
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Basic Salary: " + basic);
        System.out.println("HRA: " + hra);
        System.out.println("Allowance: " + allowance);
        System.out.println("Deduction: " + deduction);
        System.out.println("Net Salary: " + netSalary());
    }
    public String getEmployeeName() {
        return employeeName;
    }
}
public class EmployeeSalary {
    public static void main(String[] args) {
        Employee emp1 = new Employee("Arun", 20000, 5000, 3000, 2000);
        Employee emp2 = new Employee("Bala", 25000, 6000, 4000, 3000);
        Employee emp3 = new Employee("Kumar", 15000, 3000, 2000, 1000);
        Employee emp4 = new Employee("Ravi", 30000, 7000, 5000, 4000);
        emp1.display();
        System.out.println("____________________");
        emp2.display();
        System.out.println("____________________");
        emp3.display();
        System.out.println("____________________");
        emp4.display();
        System.out.println("____________________");
        Employee[] emp = {emp1, emp2, emp3, emp4};
        int total = 0;
        Employee highest = emp[0];
        Employee lowest = emp[0];
        for (int i = 0; i < emp.length; i++) {
            int salary = emp[i].netSalary();
            total = total + salary;
            if (salary > highest.netSalary()) {
                highest = emp[i];
            }
            if (salary < lowest.netSalary()) {
                lowest = emp[i];
            }
        }
        System.out.println("Highest Salary Employee: "
                + highest.getEmployeeName());
        System.out.println("____________________");
        System.out.println("Highest Net Salary: "
                + highest.netSalary());
        System.out.println("____________________");
        System.out.println("Lowest Salary Employee: "
                + lowest.getEmployeeName());
        System.out.println("____________________");
        System.out.println("Lowest Net Salary: "
                + lowest.netSalary());
        System.out.println("____________________");
        System.out.println("Company Total Net Salary: " + total);
        System.out.println("____________________");
    }
}

