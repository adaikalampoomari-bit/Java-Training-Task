import java.util.Scanner;

class Employee {
    private String name;
    private String id;
    private double basicSalary;

    Employee(String name, String id, double salary) {
        this.name = name;
        this.id = id;
        this.basicSalary = salary;
    }

    String getName() {
        return name;
    }

    String getId() {
        return id;
    }

    double getBasicSalary() {
        return basicSalary;
    }

    double calculateSalary() {
        return basicSalary;
    }
}