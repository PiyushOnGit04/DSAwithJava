package OOPs.Interfaces;

public class Book implements A, B{
    @Override
    public void afun(){
        System.out.println("this is a");
    }
    @Override
    public void bfun(){
        System.out.println("this is b");
    }
    public static void main(String[] args) {
//        A a = new A();
    }
}
