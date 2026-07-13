package OOPs;

public class Arraylists {
    public static class CustomArrayList{
        private int DEFAULT_SIZE = 10;
        int[] data = new int[DEFAULT_SIZE];
        private int size = 0;
        CustomArrayList(int size){
            this.DEFAULT_SIZE = size;
        }
         public void add(int num){
            if(isFull()){
                resize();
            }
            data[size++] = num;
         }

         public void remove(int idx){
            for(int i = idx; i<data.length-1; i++){
                data[i] = data[i+1];

            }
            size--;
         }

         public void set(int idx, int num){
            data[idx] = num;
         }

        private void resize() {
            int[] temp = new int[data.length * 2];

            // copy the elements of previous array into new array
            for(int i = 0; i<data.length; i++){
                temp[i] = data[i];
            }
            data = temp;
        }

        private boolean isFull() {
            return size == data.length;
        }
        private int listSize(){
            return size;
        }
        private void showList(){
            for(int i = 0 ; i < data.length; i++){
                System.out.print(data[i]+ " ");
            }
        }
    }
    public static void main(String[] args){
        CustomArrayList list = new CustomArrayList(5);
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);
        list.add(7);
        list.add(8);
        list.add(9);
        list.add(10);
        list.add(11);
        list.add(12);
        list.remove(1);
        list.set(2,9);
        list.set(1,8);
        list.showList();
        System.out.println();
        System.out.println("size : "+list.listSize());

        Runnable r = () -> System.out.println("Hello from lambda!");
        r.run(); // Output: Hello from lambda!  
    }
}
