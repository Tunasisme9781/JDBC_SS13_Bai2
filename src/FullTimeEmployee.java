public class FullTimeEmployee extends Employee implements BonusEligible{
    private double baseSalary;
    @Override
    public double calculateBonus() {
        return baseSalary*0.1;
    }

    @Override
    public double calculateSalary() {
        return baseSalary;
    }

    public FullTimeEmployee() {
    }

    public FullTimeEmployee(String id, String name, double baseSalary) {
        super(id, name);
        this.baseSalary = baseSalary;
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.printf("Base Salary: %.0f%n" , baseSalary);
    }
}
