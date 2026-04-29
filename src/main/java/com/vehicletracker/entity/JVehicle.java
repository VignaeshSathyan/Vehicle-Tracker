package main.java.com.vehicletracker.entity;

public class JVehicle {
        /*
         * \
         * Add new vehicle
         * 
         * Update vehicle details
         * 
         * Delete a vehicle
         * 
         * View all registered vehicles
         * 
         * Filter by fuel type (e.g., petrol, diesel, electric)
         * 
         * Show only active (in-use) vehicles
         * 
         * 
         * VehicleId	INT (auto-increment primary key)
                 ownerName	VARCHAR(100)
                vehicleType	VARCHAR(50) (Car, Bike, etc.)
                fuelType	VARCHAR(30) (Petrol, Diesel, Electric)
                regNumber	VARCHAR(20) (unique)
         */

    private int vehicleId;
    private String ownerName;
    private String vehicleType;
    private String fuelType;
    private String regNumber;
    private boolean isActive;
    //get is for getting the value for printing 
    //set is for setting the value for the instance



    public JVehicle(){

    }

    public JVehicle(int vehicleId, String ownerName, String vehicleType, String fuelType, String regNumber, boolean isActive) {
        this.vehicleId = vehicleId;
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.fuelType = fuelType;
        this.regNumber = regNumber;
        this.isActive = isActive;
    }

    
    public boolean setIsActive() {
        return this.isActive;
    }

    public boolean getIsActive() {
        return this.isActive;
    }

    public void setIsActive(boolean isActive) {
        this.isActive = isActive;
    }

    public int getVehicleId(){
        return this.vehicleId;
    }

    public void setVehicleId(int vehicleId){
        this.vehicleId = vehicleId;
    }

    public String getOwnerName() {
        return this.ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getVehicleType() {
        return this.vehicleType;
    }

    public void setVehicleType(String VehicleType) {
        this.vehicleType = VehicleType;
    }

    public String getFuelType() {
        return this.fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public String getRegNumber() {
        return this.regNumber;
    }

    public void setRegNumber(String regNumber) {
        this.regNumber = regNumber;
    }

    @Override
    public String toString(){
        return
         "vehicleId" +" "+vehicleId + " " + 
         "ownerName" + " " + ownerName + " " + 
         "vehicleType"+" " + vehicleType +" "+
          "fuelType" +" "+ fuelType + " "+
           "regNumber"+" "+ regNumber;

    }

}
