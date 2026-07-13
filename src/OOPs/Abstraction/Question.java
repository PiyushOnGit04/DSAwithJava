package OOPs.Abstraction;

public class Question {
   static abstract public class Employee{
        String name;
        int id;
        double baseSalary;

        abstract void calculate();
        abstract void displayInfo();

    }
    static class Manager extends Employee{
        double bonus;
        void calculate(){
            System.out.println("Total salary :"+(baseSalary+bonus));
        }
        void displayInfo(){
            System.out.println("Name : "+name);
            System.out.println("id : "+id);
        }
    }
    static class Programmer extends Employee{
        double overtimerate;
        int overtime;
        void calculate(){
            System.out.println("Total rate : "+overtimerate*overtime);
        }
        void displayInfo(){
            System.out.println("Name : "+name);
            System.out.println("id : "+id);
        }
    }

    public static void main(String[] args) {
        Manager mg1 = new Manager();
        mg1.id = 1111;
        mg1.name = "Aman";
        mg1.baseSalary = 40000.34;
        mg1.bonus = 3500.92;

        mg1.displayInfo();
        mg1.calculate();

        Programmer p1 = new Programmer();
        p1.id = 2111;
        p1.name = "Alex";
        p1.overtimerate = 1002.2;
        p1.overtime = 3;
    }
}
