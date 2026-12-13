// Demonstrates Encapsulation, Inheritance, Abstraction, and Polymorphism
abstract class Employee {
    private final String name;
    private final int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() { return name; }
    public int getId() { return id; }

    public abstract double calculateMonthlyPay();
}

class FullTimeDeveloper extends Employee {
    private final double annualSalary;

    public FullTimeDeveloper(String name, int id, double annualSalary) {
        super(name, id);
        this.annualSalary = annualSalary;
    }

    @Override
    public double calculateMonthlyPay() {
        return annualSalary / 12.0;
    }
}

public class OOPPrinciplesDemo {
    public static void main(String[] args) {
        Employee emp = new FullTimeDeveloper("Sampriti", 101, 480000.0);
        System.out.println(emp.getName() + " (ID: " + emp.getId() + ") Monthly Pay: " + emp.calculateMonthlyPay());
    }
}
