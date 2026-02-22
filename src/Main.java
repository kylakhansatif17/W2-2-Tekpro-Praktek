import id.ac.polban.employee.model.*;
import id.ac.polban.employee.service.EmployeeService;

public class Main {

    public static void main(String[] args) {

        // Membuat Department
        Department it = new Department("IT");
        Department hr = new Department("HR");

        // Membuat Employment Type
        EmploymentType fulltime = new EmploymentType("Full-Time");
        EmploymentType contract = new EmploymentType("Contract");

        // Membuat Employee
        Employee emp1 = new Employee( "Kyla", it, fulltime, 5000000);
        Employee emp2 = new Employee( "Aulia", hr, contract, 4000000);

        // Membuat Service
        EmployeeService service = new EmployeeService();

        service.addEmployee(emp1);
        service.addEmployee(emp2);

        // Menampilkan Data
        System.out.println("=== DATA EMPLOYEE ===");
        tampilEmployee(emp1);
        tampilEmployee(emp2);

        // Kenaikan Gaji
        service.raiseSalary(1, 10);

        System.out.println("\n=== SETELAH KENAIKAN GAJI ===");
        tampilEmployee(service.getEmployee(1));

        // Static Method
        System.out.println("\nTotal Department: " + Department.getDepartmentCount());
    }

    // Method bantu untuk tampilkan data
    public static void tampilEmployee(Employee emp) {
        System.out.println("ID        : " + emp.getId());
        System.out.println("Nama      : " + emp.getName());
        System.out.println("Department: " + emp.getDepartment().getName());
        System.out.println("Type      : " + emp.getType().getType());
        System.out.println("Salary    : " + emp.getSalary());
        System.out.println("----------------------------");
    }
}