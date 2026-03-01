package string_prc;
//we can use either constructor or getter and setter  beacuse variable is private , if you access outside class then we have use getter nad setter
class Vehicle{
    private int noPlate;
    private String vehiName;


//    public Vehicle(int noPlate, String vehiName) {
//        this.noPlate = noPlate;
//        this.vehiName = vehiName;
//    }

    public String toString(){
        return "Vehicle name is : "+vehiName+" No plate is : "+noPlate;
    }

    public int getNoPlate() {
        return noPlate;
    }

    public void setNoPlate(int noPlate) {
        this.noPlate = noPlate;
    }

    public String getVehiName() {
        return vehiName;
    }

    public void setVehiName(String vehiName) {
        this.vehiName = vehiName;
    }
}
public class Car {
    public static void main(String[] args) {
        Vehicle vehicle = new Vehicle();
//        System.out.println(vehicle.toString());
        vehicle.setVehiName("BMW");
        vehicle.setNoPlate(235);
        System.out.println(vehicle.getNoPlate());
        System.out.println(vehicle.getVehiName());
        System.out.println(vehicle.toString());




    }
}
