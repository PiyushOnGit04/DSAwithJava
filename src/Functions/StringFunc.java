package Functions;

public class StringFunc {
    public static void main(String[] args) {
        System.out.println(greeting());
        System.out.println(apologize());
    }
    static String greeting(){
        String greet  = "Hello User";
        return greet;
    }

    static String apologize(){
        return "Sorry!";
    }
}
