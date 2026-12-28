public class CommissionEmployee extends Employee {
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary, double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return this.salesTotal;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + (this.salesTotal * this.commissionRate);
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}
