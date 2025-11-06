public class Main {
    public static void main(String[] args) {
        // Inicializar el administrador
        EmployeeManager manager = new EmployeeManager();

        // Agregar nuevos empleados al sistema
        Employee emp1 = new Employee("Juan Perez", 30, 50000);
        Employee emp2 = new Employee("Ana Gomez", 25, 75000);
        Employee emp3 = new Employee("Luis Torres", 45, 62000);

        manager.addEmployee(emp1);
        manager.addEmployee(emp2);
        manager.addEmployee(emp3);

        // Mostrar la información de todos los empleados
        manager.displayAllEmployeesInformation();

        // Calcular y mostrar el salario mensual de todos los empleados
        manager.calculateAndDisplayAllMonthlySalaries();
        
        // Ejemplo de cálculo individual usando el método de Employee
        int salaryAna = emp2.calculateMonthlySalary(10000, 5000); 
        System.out.printf("Salario Real de Ana Gomez: $%d%n", salaryAna);
    }
    
}
