package BuPashaTugas;

public class Car {
    int numDoors;
    boolean isElectric;

    public Car() {
        numDoors = 4;
        isElectric = false;
    }

    public Car(int numDoors, boolean isElectric) {}

    public void printCarInfo() {
        System.out.println("Number of doors: " + numDoors);
        System.out.println("Is electric: " + isElectric);
    }
}
