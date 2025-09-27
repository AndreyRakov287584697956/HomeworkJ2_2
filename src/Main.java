interface Transport{
    void move();
}

class Car implements Transport{
    public void move(){
        System.out.println("Машина едет...");
    }
}

class Bike implements Transport{
    public void move(){
        System.out.println("Велосипед едет...");
    }
}

class TransportManager{
    public void startTransport(Transport transport){
        transport.move();
    }
}
public class Main {
    public static void main(String[] args) {
        TransportManager transportManager = new TransportManager();
        Car car = new Car();
        Bike bike = new Bike();
        transportManager.startTransport(car);
        transportManager.startTransport(bike);
    }
}