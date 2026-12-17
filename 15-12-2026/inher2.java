
class Employee{
    int id;
    String name;
    double salary;

    Employee(){
        id=0;
        name="not assigned";
        salary = 0.0;
    }

    Employee(int id, String name, double salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void displayEmployee(){
        System.out.println("Employee id: "+id);
        System.out.println("Name of the employee: "+name);
        System.out.println("Salary of the employee: "+salary);
    }
}

class Manager extends Employee {
    double bonuspercentage;
    int teamsize;

    Manager(){
        super();
        bonuspercentage=0.0;
        teamsize =0;
    }

    Manager(int id, String name, double salary,
        double bonuspercentage, int teamsize){
            super(id, name, salary);
            this.bonuspercentage =bonuspercentage;
            this.teamsize =teamsize;
    }

    double calculatesalary(){
        double bonus = salary*bonuspercentage/100;
        return salary +bonus;
    }

    void displayDetials(){
        displayEmployee();

        System.out.println("Bonus percent: "+ bonuspercentage +" %");
        System.out.println("Team Size: " + teamsize);
        System.out.println("Total Salary: " + calculatesalary());
    }
}

public class inher2{
    public static void main(String[] args) {
        Manager m1=new Manager(101,"Arjun",5000,20,5);
        Manager m2=new Manager();

        System.out.println("Manager1");
        m1.displayDetials();
        System.out.println("Manager2");
        m2.displayDetials();
    }
}