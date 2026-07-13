package OOPs.Interfaces;

public class Main {
    public static class  Car implements Brake, Engine{

        @Override
        public void brake() {
            System.out.println("Applying car brakes");
        }

        @Override
        public void start() {
            System.out.println("Starting the car");
        }

        @Override
        public void stop() {
            System.out.println("Car Stopped");
        }

        @Override
        public void acc() {
            System.out.println("Accelerating the car");
        }
    }

    public static class Media implements Music{
        @Override
        public void start(){
            System.out.println("Playing music");
        }
        @Override
        public void stop(){
            System.out.println("Music Stooped");
        }
    }
    public static void main(String[] args){
        Car car = new Car();
        car.start();
        car.acc();

        Media song = new Media();
        song.start();
        song.stop();
    }
}
