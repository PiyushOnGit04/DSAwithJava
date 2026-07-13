package OOPs;

public class inheritance {
    public static class box{
        int l;
        int b;
        int h;

        void display(){
            System.out.println("length : "+l+ " breadth : "+b+" height : "+h);
        }
    }

    public static class boxsolid extends box{
        int weight;
        void display(){
            System.out.println("length : "+l+ " breadth : "+b+" height : "+h+ " weight : "+weight);
        }
    }
    public static void main(String[] args) {
        boxsolid b1 = new boxsolid();
        b1.l = 2;
        b1.b = 3;
        b1.h = 4;
        b1.weight = 100;
        b1.display();

        box b2 = new box();
        b2.l = 4;
        b2.b = 3;
        b2.h = 6;
        b2.display();
    }
}
