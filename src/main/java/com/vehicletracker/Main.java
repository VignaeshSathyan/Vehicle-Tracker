package main.java.com.vehicletracker;

import java.util.List;
import java.util.Scanner;

import main.java.com.vehicletracker.entity.JVehicle;
import main.java.com.vehicletracker.service.VehicleService;
import main.java.com.vehicletracker.service.VehicleServiceImpl;

public class Main {
    public static void main(String[] args) {
        while (true) {
            Scanner sc = new Scanner(System.in);
            VehicleService vehicleService = new VehicleServiceImpl();

            System.out.println("\n" + "Inventory Management System");
            System.out.println("1. Add Vehicle");
            System.out.println("2. update Vehicle");
            System.out.println("3. Delete Vehicle");
            System.out.println("4. View All Vehicle");
            System.out.println("5. Search By FuelType");
            System.out.println("6. Filter In-Active Vehicle");
            System.out.println("7. EXIT");
            System.out.println("Enter the Value pls");
            int ch = sc.nextInt();
            sc.nextLine();
            switch (ch) {
                case 1 -> addProducts(vehicleService , sc);
                case 2 -> updateVehicle(vehicleService , sc);
                case 3 -> deleteVehicle(vehicleService , sc);
                case 4 -> viewAllVehicles(vehicleService);
                case 5 -> searchByFuelType(vehicleService , sc);
                case 6 -> filterByActive(vehicleService);
                case 7 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default ->  System.out.println("Invalid Choice");
            }
        }
    }
    
    /**
     * ownerName VarChar(30) NOT NULL,
     * vehicleType VARCHAR(50) NOT NULL ,
     * fuelType VARCHAR(30) NOT NULL ,
     * regNumber VARCHAR(20) ,
     * isActive boolean NOT NULL
     */ 

    public static void addProducts(VehicleService service, Scanner sc) {
        System.out.println("Enter the Owner Name");
        String ownerName = sc.nextLine();
        System.out.println("Enter the Vehicle Type");
        String  vehicleType= sc.nextLine();
        System.out.println("Enter the fuel Type");
        String fuelType = sc.nextLine();
        System.out.println("Enter the vehicle Register Number");
        String regNumber = sc.nextLine();
        System.out.println("Enter weather the vehicle is active or not (true / false)");
        boolean isActive = sc.nextBoolean();
        JVehicle jv = new JVehicle(0,ownerName , vehicleType , fuelType , regNumber , isActive);
        System.out.println(service.addVehicle(jv));
    }

    public static void updateVehicle(VehicleService service ,Scanner sc) {
        System.out.println("Enter the Id of the vehicle to be Updated");
        int vehicleId = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the Owner Name");
        String ownerName = sc.nextLine();
        System.out.println("Enter the Vehicle Type");
        String vehicleType = sc.nextLine();
        System.out.println("Enter the fuel Type");
        String fuelType = sc.nextLine();
        System.out.println("Enter the vehicle Register Number");
        String regNumber = sc.nextLine();
        System.out.println("Enter weather the vehicle is active or not (true / false)");
        boolean isActive = sc.nextBoolean();
        JVehicle jv = new JVehicle(vehicleId , ownerName , vehicleType , fuelType , regNumber, isActive);
        System.out.println(service.updateVehicle(jv));
    }

    public static void deleteVehicle(VehicleService service ,Scanner sc) {
        System.out.println("Enter the id to delete the record");
        int vehicleId = sc.nextInt();
        System.out.println(service.deleteVehicle(vehicleId));
    }
    public static void viewAllVehicles(VehicleService service) {
        List<JVehicle> list = service.viewAllVehicles();
        if(list.isEmpty()){
            System.out.println("no records present");
        }
        else{
          list.forEach(System.out::println);   
        }
    }
    public static void searchByFuelType(VehicleService service , Scanner sc) {
        System.out.println("Enter the type of fuel");
        String fuel = sc.nextLine();
        List<JVehicle> list = service.searchByFuelType(fuel);
        if(list.isEmpty()){
            System.out.println("There are no records of the type" + fuel);
        }
        else{
            list.forEach(System.out :: println);
        }
    }
    public static void filterByActive(VehicleService service) {
        List<JVehicle> list = service.filterByActive();
        if(list.isEmpty()){
            System.out.println("There are no active vehicles");
        }
        else{
            list.forEach(System.out :: println);
        }
    }

}
