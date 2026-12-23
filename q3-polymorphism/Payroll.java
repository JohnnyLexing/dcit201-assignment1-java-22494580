// John Fofie JNR | 22494580 | Question 3
public class Payroll {
    public static final double DEFAULT_BONUS_PERCENT = 10.0;

    public double calculateBonus(Employee employee) {
        return calculateBonus(employee, DEFAULT_BONUS_PERCENT);
    }

    public double calculateBonus(Employee employee, double percent) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }
        if (percent < 0) {
            throw new IllegalArgumentException("Bonus percentage cannot be negative");
        }
        return employee.calculatePay() * percent / 100.0;
    }

    public static double totalPayroll(Employee[] employees) {
        double total = 0.0;
        if (employees == null) {
            return total;
        }
        for (Employee employee : employees) {
            if (employee != null) {
                total += employee.calculatePay();
            }
        }
        return total;
    }
}