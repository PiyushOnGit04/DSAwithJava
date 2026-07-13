package Queue;
import java.util.Queue;
import java.util.LinkedList;
public class CircularGame {
    public static void main(String[] args) {
        System.out.println(findTheWinner(5,3));
    }
    public static int findTheWinner(int n, int k) {
            Queue<Integer> q = new LinkedList<>();
            for(int i = 1; i <= n; i++){
                q.add(i);
            }
        System.out.println(q);
            while(q.size()>1){
                for(int j = 1 ; j < k; j++){
                    q.add(q.remove());
                }
                q.remove();
            }
        System.out.println(q);
            return q.peek();
        }
    }

