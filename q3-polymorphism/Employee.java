// John Fofie JNR | 22494580 | Question 3
public class Employee {
    protected String name;
    protected String employeeId;
    protected double baseSalary;

    public Employee(String name, String employeeId) {
        this(name, employeeId, 0.0);
    }

    public Employee(String name, String employeeId, double baseSalary) {
        this.name = name;
        this.employeeId = employeeId;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public String getRole() {
        return "Employee";
    }

    public double calculatePay() {
        return baseSalary;
    }

    @Override
    public String toString() {
        return getRole() + " [" + employeeId + "] " + name
            + " - Pay: GHS " + String.format("%.2f", calculatePay());
    }
}