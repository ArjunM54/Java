class Employee {

    int id;
    String name;
    double salary;

    static int nextId = 1001;
    static int count = 0;

    Employee(String name, double salary) {
        id = nextId++;
        this.name = name;
        this.salary = salary;
        count++;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println();
    }

    static void totalEmployees() {
        System.out.println("Total Employees: " + count);
    }
}

public class Employeepayroll {
    public static void main(String[] args) {

        Employee e1 = new Employee("Arun", 20000);
        Employee e2 = new Employee("Bala", 25000);
        Employee e3 = new Employee("Kumar", 30000);
        Employee e4 = new Employee("Ravi", 35000);
        Employee e5 = new Employee("Ajay", 40000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        Employee.totalEmployees();
    }
}