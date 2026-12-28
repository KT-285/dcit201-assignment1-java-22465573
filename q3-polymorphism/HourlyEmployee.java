public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, int staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        } else {
            double normalPay = 160 * hourlyRate;
            double extraHours = hoursWorked - 160;
            double overtimePay = extraHours * hourlyRate * 1.5;
            return normalPay + overtimePay;
        }
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}