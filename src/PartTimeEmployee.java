public class PartTimeEmployee extends Employee {

    public PartTimeEmployee(String id, String name, int workingHours, double hourlyRate) {
        super(id, name);
        this.workingHours = workingHours;
        this.hourlyRate = hourlyRate;
    }

    public PartTimeEmployee() {
    }

    private int workingHours;
    private double hourlyRate ;
    @Override
    public double calculateSalary() {
        return workingHours * hourlyRate;
    }

    public int getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(int workingHours) {
        this.workingHours = workingHours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Working Hours: " + workingHours);
        System.out.println("Hourly Rate: " + hourlyRate);
    }
}
