package TASK1;



public class Car {
    String carMake;
    String carModel;
    int manufacturingYear;

    public void addCarDetails(String make, String model, int year)
    {
        this.carMake=make;
        this.carModel=model;
        this.manufacturingYear=year;
    }
    public String displayDetails()
    {
        return "Car Make: " + carMake + ", Car Model: " + carModel + ", Manufacturing Year: " + manufacturingYear;
    }

    public static void main(String args[])
    {
        Car car=new Car();
        
        car.addCarDetails("Toyota", "Camry", 2020);
        System.out.println(car.displayDetails());
    }
}
