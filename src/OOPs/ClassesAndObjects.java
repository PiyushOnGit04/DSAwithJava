package OOPs;

public class ClassesAndObjects {
    public static class Student{
        String name;
        int rno;
        double cgpa;

        public void display() {
            System.out.println("Name: " + name + ", Roll No: " + rno + ", CGPA: " + cgpa);
        }
        void getRno(){
            System.out.println(rno);
        }
    }
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.name = "Aman";
        s1.rno = 1;
        s1.cgpa = 8.3;
        s1.display();

        Student s2 = new Student();
        s2.name = "Piyush";
        s2.rno = 12;
        s2.cgpa = 9.4;
        s2.display();

        Student s3 = new Student();
        s3.name = "Priyansh";
        s3.rno = 14;
        s3.cgpa = 9.1;
        s3.getRno();
    }
}
