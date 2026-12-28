public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Ama Mensah", "STF-001", 4500.00);
        staff[1] = new HourlyEmployee("Kwame Boateng", "STF-002", 25.00, 175.0);
        staff[2] = new CommissionEmployee("Efua Owusu", "STF-003", 2000.00, 15000.00, 0.10);
        staff[3] = new Intern("Kofi Asante", "STF-004");

        System.out.println("--- Staff List ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n--- Bonus Calculations (for " + staff[0].getName() + ") ---");
        System.out.printf("Default Bonus (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom Bonus (15%%): GHS %.2f%n", Payroll.calculateBonus(staff[0], 15.0));

        System.out.println("\n--- Employee Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
