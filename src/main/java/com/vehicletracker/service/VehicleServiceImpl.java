package main.java.com.vehicletracker.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import main.java.com.vehicletracker.entity.JVehicle;
import main.java.com.vehicletracker.util.DbConnectionUtil;

public class VehicleServiceImpl implements VehicleService {

    @Override
    public String addVehicle(JVehicle vehicle) {
        String query = "INSERT INTO regvehicle (ownerName,vehicleType,fuelType,regNumber,isActive) VALUES (?,?,?,?,?)";
        try (Connection con = DbConnectionUtil.getConnection(); PreparedStatement ps = con.prepareStatement(query)) {
            ps.setString(1, vehicle.getOwnerName());
            ps.setString(2, vehicle.getVehicleType());
            ps.setString(3, vehicle.getFuelType());
            ps.setString(4, vehicle.getRegNumber());
            ps.setBoolean(5, vehicle.setIsActive());

            int result = ps.executeUpdate();
            return result > 0 ? "The Vehicle Has been added  Successfully" : "Issues in adding the vehicle";
        } catch (SQLException e) {
            return "error in updating the value in the db" + e.getMessage();
        } catch (Exception e) {
            return "Error caught during adding the vehicle" + e.getMessage();
        }
    };

    @Override
    public String updateVehicle(JVehicle vehicle) {
        String query = "UPDATE regvehicle SET ownerName = ? , vehicleType = ? , fuelType = ? , regNumber = ? , isActive = ? WHERE VehicleId = ? ";
        try (Connection con = DbConnectionUtil.getConnection(); PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, vehicle.getOwnerName());
            ps.setString(2, vehicle.getVehicleType());
            ps.setString(4, vehicle.getFuelType());
            ps.setString(3, vehicle.getRegNumber());
            ps.setBoolean(5, vehicle.getIsActive());
            ps.setInt(6, vehicle.getVehicleId());

            int result = ps.executeUpdate();
            return result > 0 ? "The data has been successfully Updated" : "Error in Updating the data";

        } catch (SQLException e) {
            return "Error updating the data" + e.getMessage();
        } catch (Exception e) {
            return "Error in updating the value" + e.getMessage();
        }

    };

    @Override
    public String deleteVehicle(int vehicleId) {
        String query = "DELETE FROM regvehicle WHERE vehicleId = ?";
        try (Connection con = DbConnectionUtil.getConnection(); PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, vehicleId);
            int result = ps.executeUpdate();
            return result > 0 ? "The Vehicle Has been Deleted Successfully" : "Issues in deleting the vehicle";

        } catch (SQLException e) {
            return "error in Deleting the value in the db" + e.getMessage();
        } catch (Exception e) {
            return "Error caught during Deleting the vehicle" + e.getMessage();
        }
    }

    @Override

    public List<JVehicle> viewAllVehicles() {
        String query = "SELECT * FROM regvehicle";
        List<JVehicle> list = new ArrayList<>();
        try (Connection con = DbConnectionUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(query);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(extractVehicle(rs));
            }
        } catch (SQLException e) {
            System.out.println("error in Deleting the value in the db" + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error caught during Deleting the vehicle" + e.getMessage());
        }

        return list;
    };

    @Override
    public List<JVehicle> searchByFuelType(String Type) {
        String query = "SELECT * FROM regvehicle WHERE fuelType = ?";
        List<JVehicle> list= new ArrayList<>();
        try (Connection con = DbConnectionUtil.getConnection();
                PreparedStatement ps = con.prepareStatement(query);) {
                ps.setString(1, Type);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                   list.add(extractVehicle(rs));
                   /*
                   similar to doing JVechile jv = new Jvechile();
                   and setting the values and adding the setted calues to the list instead we can create a method and do this
                   */ 
                }
                rs.close();
            
        } catch(SQLException e){
            System.out.println("Error in fetching the data from the db" + e.getMessage());
        }catch (Exception e) {
            System.out.println("Exception Occured" + e.getMessage());
        }
        return list;
    };

    @Override
    public List<JVehicle> filterByActive() {
        String query = "SELECT * FROM regvehicle WHERE isActive = true";
        List<JVehicle> list = new ArrayList<>();
        try (Connection con = DbConnectionUtil.getConnection() ; PreparedStatement ps = con.prepareStatement(query);ResultSet rs = ps.executeQuery()){
            while (rs.next()) {
                list.add(extractVehicle(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error in fetching the data from the db" + e.getMessage());
        } catch (Exception e) {
            System.out.println("Exception Occured" + e.getMessage());
        }
        return list;
    };

    private static JVehicle extractVehicle (ResultSet rs){
        try{
           return new JVehicle(
                rs.getInt("VehicleId"),
                rs.getString("ownerName"),
                rs.getString("vehicleType"),
                rs.getString("fuelType"),
                rs.getString("regNumber"),
                rs.getBoolean("isActive")
            );
        } catch(SQLException e){
            System.out.println("Error in extractVehicle");
            return null;
        }

    }

}
