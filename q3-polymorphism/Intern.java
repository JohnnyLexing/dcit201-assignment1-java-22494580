// John Fofie JNR | 22494580 | Question 3
public class Intern extends Employee {
    public Intern(String name, String employeeId, double stipend) {
        super(name, employeeId, stipend);
    }

    @Override
    public String getRole() {
        return "Intern";
    }

    @Override
    public double calculatePay() {
        return baseSalary;
    }
}