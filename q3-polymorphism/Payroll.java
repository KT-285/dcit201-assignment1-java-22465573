public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (int i = 0; i < staff.length; i++) {
            total += staff[i].calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100);
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee he) {
            return e.getName() + " worked " + he.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee ce) {
            return e.getName() + " sold GHS " + ce.getSalesTotal() + " worth of goods.";
        } else {
            return e.getName() + " is on a fixed amount.";
        }
    }
}