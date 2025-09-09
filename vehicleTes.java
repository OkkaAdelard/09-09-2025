package BuPashaTugas;

public class vehicleTes {
    public static void main(String[] args) {
        vehicle car = new vehicle();
        car.print();

        vehicle pickUp = new vehicle("TDR-3000", 15);
        pickUp.print();
    }
}
