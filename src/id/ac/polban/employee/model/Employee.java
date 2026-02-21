package id.ac.polban.employee.model;

public class Employee {
 
    private static int nextId = 1;

    private int id;
    private String name;
    private Department department;
    private EmploymentType type;
    private double salary;

    public Employee(String name, Department department, EmploymentType type, double salary) {
        this.id   = nextId++;
        this.name = name;
        this.department = department;
        this.type = type;
        this.salary = salary;
    }

    public static int getNextId() {
        return nextId;
    }

    public int getId(){ 
        return id; 
    }

    public String getName(){ 
        return name; 
    }

    public Department getDepartment(){ 
        return department; 
    }

    public EmploymentType getType(){ 
        return type; 
    }

    public double getSalary(){ 
        return salary; 
    }

    public void setName(String name){ 
        this.name = name; 
    }

    public void setDepartment(Department department){ 
        this.department = department; 
    }

    public void setType(EmploymentType type){ 
        this.type = type; 
    }
    
    public void setSalary(double salary){ 
        this.salary = salary; 
    }
}
    

