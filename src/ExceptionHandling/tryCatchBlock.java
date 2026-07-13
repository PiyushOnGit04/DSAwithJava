package ExceptionHandling;

public class tryCatchBlock {
    public static void main(String[] args) {
        int i = 0;
        int j = 98;

        int[] arr = {2,5,7,3,0,8};
        try {
            System.out.println(arr[3]);
            System.out.println(arr[10]);
        }

        catch (IndexOutOfBoundsException e){
            System.out.println("Index array out of bound");
        }

        try{
            int div = j/i;
            System.out.println(div);

        }

        catch(ArithmeticException e){
            System.out.println("Something went wrong "+e);
        }

    }
}
