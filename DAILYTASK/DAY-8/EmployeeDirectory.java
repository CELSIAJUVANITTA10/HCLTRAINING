
import java.util.*;

// Employee class with Comparable
class Employee implements Comparable<Employee> {

    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    // Natural ordering: employee ID ascending
    @Override
    public int compareTo(Employee other) {
        return Integer.compare(this.id, other.id);
    }

    // Fix: override equals()
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof Employee)) return false;

        Employee other = (Employee) obj;

        return this.id == other.id;
    }

    // Fix: override hashCode() whenever equals() is overridden
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "ID: " + id
                + ", Name: " + name
                + ", Department: " + department
                + ", Salary: " + salary;
    }
}


// Bug demonstration: equals() overridden but hashCode() missing
class EmployeeWithoutHashCode {

    private int id;

    public EmployeeWithoutHashCode(int id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof EmployeeWithoutHashCode)) return false;

        EmployeeWithoutHashCode other =
                (EmployeeWithoutHashCode) obj;

        return this.id == other.id;
    }

    // Intentionally missing hashCode()
}


public class EmployeeDirectory {

    public static void main(String[] args) {

        // Sample employees
        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee(104, "Arun", "IT", 75000));
        employees.add(new Employee(102, "Priya", "HR", 65000));
        employees.add(new Employee(103, "Kavin", "IT", 90000));
        employees.add(new Employee(101, "Divya", "Finance", 85000));
        employees.add(new Employee(105, "Rahul", "HR", 70000));
        employees.add(new Employee(106, "Meena", "IT", 95000));
        employees.add(new Employee(107, "Sanjay", "Finance", 80000));

        // 1. HashMap - Employee lookup by ID
        Map<Integer, Employee> employeeMap = new HashMap<>();

        for (Employee employee : employees) {
            employeeMap.put(employee.getId(), employee);
        }

        System.out.println("1. EMPLOYEE LOOKUP");

        int searchId = 103;

        Employee found = employeeMap.get(searchId);

        if (found != null) {
            System.out.println("Employee found: " + found);
        } else {
            System.out.println("Employee not found");
        }


        // 2. HashMap merge() - Department frequency count
        Map<String, Integer> departmentCount = new HashMap<>();

        for (Employee employee : employees) {
            departmentCount.merge(
                    employee.getDepartment(),
                    1,
                    Integer::sum
            );
        }

        System.out.println("\n2. DEPARTMENT FREQUENCY");

        departmentCount.forEach((department, count) ->
                System.out.println(department + ": " + count)
        );


        // 3. TreeMap - Department-wise employee report
        Map<String, List<Employee>> departmentReport = new TreeMap<>();

        for (Employee employee : employees) {
            departmentReport
                    .computeIfAbsent(
                            employee.getDepartment(),
                            key -> new ArrayList<>()
                    )
                    .add(employee);
        }

        System.out.println("\n3. DEPARTMENT REPORT");

        departmentReport.forEach((department, employeeList) -> {
            System.out.println("\nDepartment: " + department);

            for (Employee employee : employeeList) {
                System.out.println(employee);
            }
        });


        // 4. Comparable - Sort employees by ID
        Collections.sort(employees);

        System.out.println("\n4. EMPLOYEES SORTED BY ID");

        for (Employee employee : employees) {
            System.out.println(employee);
        }


        // 5. Comparator chain - Top 5 highest-paid employees
        List<Employee> topFive = new ArrayList<>(employees);

        topFive.sort(
                Comparator.comparingDouble(Employee::getSalary)
                        .reversed()
                        .thenComparing(Employee::getName)
        );

        System.out.println("\n5. TOP 5 HIGHEST-PAID EMPLOYEES");

        topFive.stream()
                .limit(5)
                .forEach(System.out::println);


        // 6. Missing hashCode() bug demonstration
        System.out.println("\n6. MISSING hashCode() BUG");

        Set<EmployeeWithoutHashCode> buggySet = new HashSet<>();

        buggySet.add(new EmployeeWithoutHashCode(101));
        buggySet.add(new EmployeeWithoutHashCode(101));

        System.out.println(
                "Set size without hashCode(): " + buggySet.size()
        );

        // Fixed version
        Set<Employee> fixedSet = new HashSet<>();

        fixedSet.add(new Employee(101, "Divya", "Finance", 85000));
        fixedSet.add(new Employee(101, "Divya", "Finance", 85000));

        System.out.println(
                "Set size with equals() and hashCode(): " + fixedSet.size()
        );
    }
}
