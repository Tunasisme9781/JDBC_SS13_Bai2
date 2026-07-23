public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[10];
        employees[0] = new FullTimeEmployee("NV001","Nguyen Van A",20000000);
        employees[1] = new FullTimeEmployee("NV002","Nguyen Van B",15000000);
        employees[2] = new PartTimeEmployee("NV001","Nguyen Thi C",220,25000);
        for (int i = 0; i < employees.length; i++) {
            System.out.println("");
            if(employees[i] != null) {
                employees[i].showInfo();
                System.out.printf("Salary: %.0f%n",employees[i].calculateSalary());
                if(employees[i] instanceof FullTimeEmployee) {
                    double salary;
                    salary = ((FullTimeEmployee) employees[i]).calculateBonus();
                    System.out.println("Bonus Salary: " + salary);
                }
                else System.out.println("Not bonus");
            }
        }


    }
}
