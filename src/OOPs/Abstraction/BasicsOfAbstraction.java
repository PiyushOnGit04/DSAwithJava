package OOPs.Abstraction;

public class BasicsOfAbstraction {
    abstract static class Parent{
        void run(){
            System.out.println("Parent method running");
        }
        abstract void walk();
    }
    static class Child extends Parent{
        void walk(){
            System.out.println("Abstract class method implemented");
        }
    }

    public static void main(String[] args) {
        Child ch = new Child();
        ch.walk();
        ch.run();
    }
}
