public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Akosua Boateng", 1001, 3500);
        staff[1] = new HourlyEmployee("Kwame Asante", 1002, 25, 180);
        staff[2] = new CommissionEmployee("Yaw Owusu", 1003, 1500, 20000, 0.05);
        staff[3] = new Intern("Abena Darko", 1004);

        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i]);
        }

        System.out.println();
        System.out.println("Total payroll: GHS " + Payroll.totalPayroll(staff));

        System.out.println();
        System.out.println("10% bonus for " + staff[0].getName() + ": GHS " + Payroll.calculateBonus(staff[0]));
        System.out.println("15% bonus for " + staff[0].getName() + ": GHS " + Payroll.calculateBonus(staff[0], 15));

        System.out.println();
        for (int i = 0; i < staff.length; i++) {
            System.out.println(Payroll.describe(staff[i]));
        }
    }
}