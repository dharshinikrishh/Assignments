package weeklyassignments;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Employee {
    private String name;
    private String department;
    private int salary;

    public Employee(String name, String department, int salary) 
    {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return name + " - " + department + " - " + salary;
    }
}

public class Assignment20_EmployeeClassJavaStreamApi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> employees = Arrays.asList(
			    new Employee("Rahul", "IT", 60000),
			    new Employee("Priya", "HR", 45000),
			    new Employee("Amit", "IT", 75000),
			    new Employee("Neha", "Finance", 55000),
			    new Employee("Karan", "IT", 60000),
			    new Employee("Simran", "HR", 50000),
			    new Employee("Rohit", "Finance", 75000),
			    new Employee("Ankit", "IT", 40000)
			);
		
	//1.Find all employees whose salary is greater than 50,000 and print their names.
		//Filter + forEach()
		System.out.println("FIND ALL EMPLOYEES WHOSE SALARY IS GREATER THAN 50,000");
		employees
		.stream()
		.filter(e->e.getSalary()>50000).collect(Collectors.toList())
		.forEach(e->System.out.println(e.getName()));
		
	//2.Find all employees working in the IT department and display only their names.
		//– Filter + map()
		System.out.println("\nFIND ALL EMPLOYEES WORKING IN THE IT DEPARTMENT");
		employees
		.stream()
		.filter(e->e.getDepartment().equals("IT"))
		.map(Employee::getName)
		.collect(Collectors.toList())
		.forEach(e->System.out.println(e));
		
	//3.Sort all employees by salary in ascending order and print employee names along with their salaries.
		//sorted()
		System.out.println("\nSORT ALL EMPLOYEES BY SALARY IN ASCENDING ORDER AND PRINT EMPLOYEE NAMES");
		employees
		.stream()
		.sorted(Comparator.comparing(Employee::getSalary))
		.forEach(e->System.out.println(e.getName()+"-"+e.getSalary()));
		
	//4.Extract all employee salaries, remove duplicate salaries, and print the unique salaries in ascending order.
		//– map() + distinct() + sorted()
		System.out.println("\nEXTRACT ALL EMPLOYEE SALARIES, REMOVE DUPLICATE SALARIES, AND PRINT THE UNIQUE SALARIES IN ASCENDING ORDER");
		employees
		.stream()
		.map(e->e.getSalary())
		.distinct().sorted()
		.forEach(e->System.out.println(e));
		
	//Find employees whose salary is greater than or equal to 50,000. Extract their department names, remove duplicate departments, and print the department names in alphabetical order.
		//Question 5 – filter() + map() + distinct() + sorted()
		System.out.println("\nFIND EMPLOYEES WHOSE SALARY IS GREATER THAN OR EQUAL TO 50,000. EXTRACT THEIR DEPARTMENT NAMES, REMOVE DUPLICATE DEPARTMENTS, AND PRINT THE DEPARTMENT NAMES ");
		employees
		.stream()
		.filter(e->e.getSalary()>=50000)
		.map(Employee::getDepartment)
		.distinct().sorted()
		.forEach(e->System.out.println(e));
		
	
		
	


	}

}
