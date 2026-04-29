package main.java.com.vehicletracker.service;

import java.util.List;

import main.java.com.vehicletracker.entity.JVehicle;

public interface VehicleService {
    String addVehicle(JVehicle vehicle);
    String updateVehicle(JVehicle vehicle);
    String deleteVehicle(int vehicleId);
    List<JVehicle> viewAllVehicles();
    List<JVehicle> searchByFuelType(String Type);
    List<JVehicle> filterByActive();
}
