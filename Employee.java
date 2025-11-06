public class Employee {
    private String name;
    private int age;
    private int monthlyBaseSalary;

    public Employee(String name, int age, int monthlyBaseSalary) {
        this.name              = name;
        this.age               = age;
        this.monthlyBaseSalary = monthlyBaseSalary;
    }

    public String getName() {
        return name;
    }

    public int getBaseSalary() {
        return monthlyBaseSalary;
    }

    public int calculateMonthlySalary(int bonuses, int deductions) {
        int monthlySalary = this.monthlyBaseSalary + bonuses - deductions;

        return monthlySalary;
    }

    public String getEmployeeInformation() {
        return String.format(
            "Nombre: %s, Edad: %d, Salario Base Mensual: $%d", 
            this.name, this.age, this.monthlyBaseSalary
        );
    }
}