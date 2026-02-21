package id.ac.polban.employee.model;

public class Department {
    
 private int departmentId;
 private String name; 
 private static int departmentCount=0;

 public Department(String name) {
   departmentCount++;
   this.departmentId = departmentCount;
   this.name = name;
 }

 public String getName() {
    return name;
 }

 public void setName(String name) {
    this.name = name;
 }

 public int getDepartmentId(){
   return departmentId;
 }

 public static int getDepartmentCount(){
    return departmentCount;
 }

}
