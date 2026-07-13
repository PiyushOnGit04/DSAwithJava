package MultiThreading;

import java.time.Duration;

class A extends Thread{
    public void run(){
        for(int i = 0; i<100; i++){
            if(i == 21){
                System.out.println("Times up!!");
                return;
            }
            try{
                Thread.sleep(Duration.ofSeconds(1));
                System.out.println(i);
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
}
public class Threads {
    public static void main(String[] args) {
        A obj = new A();
        obj.start();
    }
}
