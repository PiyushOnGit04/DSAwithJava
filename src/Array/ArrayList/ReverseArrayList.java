package Array.ArrayList;
import java.util.ArrayList;
import java.util.Collections;
public class ReverseArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        //reverse

        Collections.reverse(list);

        System.out.println(list);
        ArrayList<String> words = new ArrayList<>();
        words.add("hello");
        words.add("hey");
        words.add("physics");
        words.add("bottle");

        Collections.sort(words);
        System.out.println(words);
    }
}
