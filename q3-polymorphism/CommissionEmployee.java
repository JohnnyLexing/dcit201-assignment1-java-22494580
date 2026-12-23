// John Fofie JNR | 22494580 | Question 3
public class CommissionEmployee extends Employee {
    private double salesAmount;
    private double commissionRate;

    public CommissionEmployee(String name, String employeeId, double salesAmount, double commissionRate) {
        super(name, employeeId);
        this.salesAmount = salesAmount;
        this.commissionRate = commissionRate;
    }

    public double getSalesAmount() {
        return salesAmount;
    }

    public double getCommissionRate() {
        return commissionRate;
    }

    @Override
    public String getRole() {
        return "Commission Employee";
    }

    @Override
    public double calculatePay() {
        return baseSalary + (salesAmount * commissionRate);
    }
}