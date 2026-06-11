import java.util.Scanner;
import java.util.InputMismatchException;
interface Vehicle{
    void setMake(String make);
    String getMake();
    void setModel(String model);
    String getModel();
    void setYear(int year);
    int getYear();
}

interface CarVehicle{
    void setNumberOfDoors(int numberOfDoors);
    int getNumberOfDoors();
    void setFuelType(String fuelType);
    String getFuelType();
}
interface MotorVehicle{
    void setNumberOfWheels(int numberOfWheels);
    int getNumberOfWheels();
    void setMotorCycleType(String motorCycleType);
    String getMotorCycleType();

}
interface TruckVehicle{
    void setCargoCapacity(double cargoCapacity);
    double getCargoCapacity();
    void setTranmissionType(String transmissionType);
    String getTransmissionType();
}
class Car implements Vehicle, CarVehicle{
    private String make;
    private String model;
    private int year;
    private int numberOfDoors;
    private String fuelType;

    public void setMake(String make){
        this.make = make;
    }
    public String getMake(){
        return make;
    }
    public void setModel(String model){
        this.model = model;
    }
    public String getModel(){
        return model;
    }
    public void setYear(int year){
        this.year = year;
    }
    public int getYear(){
        return year;
    }
    public void setNumberOfDoors(int numberOfDoors){
        this.numberOfDoors = numberOfDoors;
    }
    public int getNumberOfDoors(){
        return numberOfDoors;
    }
    public void setFuelType(String fuelType){
        this.fuelType = fuelType;
    }
    public String getFuelType(){
        return fuelType;
    }
    public void displayDetails(){
        System.out.println("Car Details:");
        System.out.println("Make: " + getMake());
        System.out.println("Model: " + getModel());
        System.out.println("Year: " + getYear());
        System.out.println("Number of Doors: " + getNumberOfDoors());
        System.out.println("Fuel Type: " + getFuelType());
    }

}

class MotorCycle implements Vehicle, MotorVehicle{
    private String make;
    private String model;
    private int year;
    private int numberOfWheels;
    private String motorCycleType;

    public void setMake(String make){
        this.make = make;
    }
    public String getMake(){
        return make;
    }
    public void setModel(String model){
        this.model = model;
    }
    public String getModel(){
        return model;
    }
    public void setYear(int year){
        this.year = year;
    }
    public int getYear(){
        return year;
    }
    public void setNumberOfWheels(int numberOfWheels){
        this.numberOfWheels = numberOfWheels;
    }
    public int getNumberOfWheels(){
        return numberOfWheels;
    }  
    public void setMotorCycleType(String motorCycleType){
        this.motorCycleType = motorCycleType;
    }
    public String getMotorCycleType(){
        return motorCycleType;
    }
    public void displayDetails(){
        System.out.println("MotorCycle Details:");
        System.out.println("Make: " + getMake());
        System.out.println("Model: " + getModel());
        System.out.println("Year: " + getYear());
        System.out.println("Number of Wheels: " + getNumberOfWheels());
        System.out.println("MotorCycle Type: " + getMotorCycleType());
    }

}
class Truck implements Vehicle, TruckVehicle{
    private String make;
    private String model;
    private int year;
    private double cargoCapacity;
    private String transmissionType;

    public void setMake(String make){
        this.make = make;
    }
    public String getMake(){
        return make;
    }
    public void setModel(String model){
        this.model = model;
    }
    public String getModel(){
        return model;
    }
    public void setYear(int year){
        this.year = year;
    }
    public int getYear(){
        return year;
    }
    public void setCargoCapacity(double cargoCapacity){
        this.cargoCapacity = cargoCapacity;
    }
    public double getCargoCapacity(){
        return cargoCapacity;
    }
    public void setTranmissionType(String transmissionType){
        this.transmissionType = transmissionType;
    }
    public String getTransmissionType(){
        return transmissionType;
    }
    public void displayDetails(){
        System.out.println("Truck Details:");
        System.out.println("Make: " + getMake());
        System.out.println("Model: " + getModel());
        System.out.println("Year: " + getYear());
        System.out.println("Cargo Capacity: " + getCargoCapacity());
        System.out.println("Transmission Type: " + getTransmissionType());
    }
    }
public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        try {
            System.out.println("Vehicle Information System");
            System.out.println("Choose a vehicle type:");
            System.out.println("1. Car");
            System.out.println("2. MotorCycle");
            System.out.println("3. Truck");

            int choice = input.nextInt();
            input.nextLine();

            if (choice == 1){
                createCar(input);
            }else if (choice == 2){
                createMotorCycle(input);
            }else if (choice == 3){
                createTruck(input);
            }else{
                System.out.println("Invalid choice. Please select a 1, 2, or 3.");

            } 
            
        }catch (InputMismatchException e){
            System.out.println("Invalid input. Please enter numbers where numeric values are required..");
        }catch (Exception e){
            System.out.println("An error occurred: " + e.getMessage());
        }finally {
            input.close();
        }
    }
    public static void createCar(Scanner input){
        Car car = new Car();
        System.out.print("Enter Car Make: ");
        car.setMake(input.nextLine());

        System.out.print("Enter Car Model: ");
        car.setModel(input.nextLine());

        System.out.print("Enter Year of Manufacture: ");
        int year = input.nextInt();
        input.nextLine();
        if (year <= 0){
            System.out.println("Year must be a positive number.");
            return;
        }
        car.setYear(year);

        System.out.print("Enter Number of Doors: ");
        int numberOfDoors = input.nextInt();
        input.nextLine();
        if (numberOfDoors <= 0){
            System.out.println("Number of doors must be a positive number.");
            return;
        }
        car.setNumberOfDoors(numberOfDoors);

        System.out.print("Enter Fuel Type (petrol, diesel, electric): ");
        String fuelType = input.nextLine();
        if (!isvalidFuelType(fuelType)){
            System.out.println("Invalid fuel type. Please enter petrol, diesel, or electric.");
            return;
        }
        car.setFuelType(fuelType);

        car.displayDetails();

    }
        
    
    public static void createMotorCycle(Scanner input){
        MotorCycle motorCycle = new MotorCycle();

        System.out.print("Enter MotorCycle Make: ");
        motorCycle.setMake(input.nextLine());

        System.out.print("Enter MotorCycle Model: ");
        motorCycle.setModel(input.nextLine());

        System.out.print("Enter Year of Manufacture: ");
        int year = input.nextInt();
        input.nextLine();
        if (year <= 0){
            System.out.println("Year must be a positive number.");
            return;
        }
        motorCycle.setYear(year);

        System.out.print("Enter Number of Wheels: ");
        int numberOfWheels = input.nextInt();
        input.nextLine();
        if (numberOfWheels <= 0){
            System.out.println("Invalid number of wheels. Number of wheels must be greater than zero.");
            return;
        }
        motorCycle.setNumberOfWheels(numberOfWheels);

        System.out.print("Enter Motorcycle Type: ");
        String motorcycleType = input.nextLine();
        if (!isvalidMotorCycleType(motorcycleType)){
            System.out.println("Invalid motor cycle type.");
            return;
        }
        motorCycle.setMotorCycleType(motorcycleType);

        motorCycle.displayDetails();
    }

    public static void createTruck(Scanner input){
        Truck truck = new Truck();

        System.out.print("Enter Truck Make: ");
        truck.setMake(input.nextLine());

        System.out.print("Enter Truck Model: ");
        truck.setModel(input.nextLine());

        System.out.print("Enter Year of Manufacture: ");
        int year = input.nextInt();
        input.nextLine();
        if (year <= 0){
            System.out.println("Year must be a positive number.");
            return;
        }
        truck.setYear(year);

        System.out.print("Enter Cargo Capacity (in tons): ");
        double cargoCapacity = input.nextDouble();
        input.nextLine();
        if (cargoCapacity <= 0){
            System.out.println("Invalid cargo capacity. Cargo capacity must be greater than zero.");
            return;
        }
        truck.setCargoCapacity(cargoCapacity);

        System.out.print("Enter Transmission Type (manual, automatic): ");
        String transmissionType = input.nextLine();
        if (!isValidTransmissionType(transmissionType)){
            System.out.println("Invalid transmission type. Please enter manual or automatic.");
            return;
        }
        truck.setTranmissionType(transmissionType);

        truck.displayDetails();

    }
    public static boolean isvalidFuelType(String fuelType){
        return fuelType.equalsIgnoreCase("petrol") 
            || fuelType.equalsIgnoreCase("diesel") 
            || fuelType.equalsIgnoreCase("electric");
    }
    public static boolean isvalidMotorCycleType(String motorcycleType){
        return motorcycleType.equalsIgnoreCase("cruiser") 
            || motorcycleType.equalsIgnoreCase("sport") 
            || motorcycleType.equalsIgnoreCase("touring") 
            || motorcycleType.equalsIgnoreCase("off-road") 
            || motorcycleType.equalsIgnoreCase("dirt bike");
    }
    public static boolean isValidTransmissionType(String transmissionType){
        return transmissionType.equalsIgnoreCase("manual") 
            || transmissionType.equalsIgnoreCase("automatic");
    }


}
