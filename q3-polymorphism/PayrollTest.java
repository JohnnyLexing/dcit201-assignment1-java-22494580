// John Fofie JNR | 22494580 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] employees = {
            new Employee("Ama Mensah", "EMP001", 2500.0),
            new HourlyEmployee("Kwame Asare", "EMP002", 45, 20.0),
            new CommissionEmployee("Akua Boateng", "EMP003", 50000.0, 0.08),
            new Intern("Yaw Owusu", "EMP004", 800.0)
        };

        Payroll payroll = new Payroll();

        for (Employee employee : employees) {
            System.out.println(employee);
        }

        for (Employee employee : employees) {
            System.out.printf("%s default bonus: GHS %.2f%n",
                employee.getName(), payroll.calculateBonus(employee));
        }

        System.out.println("Custom 15% bonus for Ama: GHS "
            + String.format("%.2f", payroll.calculateBonus(employees[0], 15)));
        System.out.println("Total payroll: GHS "
            + String.format("%.2f", Payroll.totalPayroll(employees)));
    }
}