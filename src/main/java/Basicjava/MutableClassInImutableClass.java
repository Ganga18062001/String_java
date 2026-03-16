package Basicjava;

class Vehicle{
    private int id;
    Vehicle(int id){
        this.id = id;
    }
    public int getId(){
        return id;
    }
}

final class Car{
    final private String company;
    final private int prize;
    final private Vehicle vehicle;

    Car(String company, int prize,Vehicle vehicle) {
        this.company = company;
        this.prize = prize;
        this.vehicle = new Vehicle(vehicle.getId());
    }

    public String getCompany() {
        return company;
    }

    public int getPrize() {
        return prize;
    }

    @Override
    public String toString() {
        return "car is "+company;
    }
    public Vehicle getVehicle(){
        return new Vehicle(vehicle.getId());
    }
}
public class MutableClassInImutableClass {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle(100000);
        Car car = new Car("maruti",100,vehicle);
        System.out.println(car.getPrize());
        System.out.println(car.getCompany());
        System.out.println(vehicle.getId());
//        System.out.println(vehicle.id);
//        vehicle.id = 200000;
//        System.out.println(vehicle.id);
        Vehicle ve = new Vehicle(2);

        Car c = new Car("bmw",200,ve);
        System.out.println(c.getPrize());
        System.out.println(c.getVehicle());

    }

}
