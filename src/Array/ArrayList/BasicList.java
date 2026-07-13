package Array.ArrayList;
import java.util.ArrayList;
public class BasicList {
    public static void main(String[] args) {
        ArrayList<Integer> l1 = new ArrayList<>();
        l1.add(3);
        l1.add(4);
        l1.add(5);
        System.out.println(l1.size());
        l1.remove(1);
        System.out.println(l1.size());
        //print using for loop
//        for(int i = 0; i<l1.size(); i++){
//            System.out.println(l1.get(i));
//        }
        
        //printing list directly
        System.out.println(l1);
    }
}
