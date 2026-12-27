// Name: Ayitey Japhet | Student ID: 22459107 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Abena Owusu", "S001", 4000),
            new HourlyEmployee("Yaw Asante", "H002", 20, 170),
            new CommissionEmployee("Esi Quaye", "C003", 1500, 20000, 0.05),
            new Intern("Kojo Addo", "I004")
        };
        for (Employee e : staff) System.out.println(e);
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));
        for (Employee e : staff) System.out.println(Payroll.describe(e));
    }
}
