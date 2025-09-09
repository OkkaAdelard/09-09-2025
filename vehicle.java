package BuPashaTugas;

public class vehicle {
    //property
    String merk;
    int milesperGallon;

    //constructor
    public vehicle(){
        merk = "Yamaha";
        milesperGallon = 20;
        }
        public vehicle (String merk, int milesperGallon){}
    //getter 
    //setter
    //method
    public void print(){
        System.out.println("Merk: " + merk);
        System.out.println("Miles per Gallon: " + milesperGallon);
    }
}