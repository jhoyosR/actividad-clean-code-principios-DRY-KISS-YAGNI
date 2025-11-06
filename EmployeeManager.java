import java.util.ArrayList;
import java.util.List;

public class EmployeeManager {
   
    private final List<Employee> employees;

    public EmployeeManager() {
        this.employees = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        if (employee != null) {
            this.employees.add(employee);
            System.out.println("Empleado agregado: " + employee.getName());
        } else {
            System.out.println("No se puede agregar un empleado nulo.");
        }
    }

    public void displayAllEmployeesInformation() {
        System.out.println("\nInformación de Todos los Empleados");
        if (employees.isEmpty()) {
            System.out.println("El sistema no tiene empleados registrados.");
            return;
        }
        
        employees.forEach(employee -> 
            System.out.println(employee.getEmployeeInformation())
        );
    }

    public void calculateAndDisplayAllMonthlySalaries() {
        System.out.println("\nSalario Mensual de Empleados");
        if (employees.isEmpty()) {
            System.out.println("El sistema no tiene empleados para calcular salario.");
            return;
        }

        int totalSalarySum = 0;

        for (Employee employee : employees) {
            int monthlySalary = employee.getBaseSalary(); 
            totalSalarySum += monthlySalary;
            System.out.printf("  - %s: $%d%n", employee.getName(), monthlySalary);
        }
        
        System.out.printf("--- Total de Salarios Mensuales: $%d%n", totalSalarySum);
    }
}