package main;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

public class Vehicle {
		private int ID;
	 private String vehicleno;
	 private String vehicleModel;
	 private String vehiclecolor;
	 private String vehicletype;
	 private String isRented;
	 private double vehicleprice;
	
	 private static List<Vehicle> vehicleList = getVehicleListFromFile();

	 public Vehicle(int ID, String vehicleno, String vehiclecolor, String vehicleModel, String vehicletype, String isRented,  double vehicleprice) {
		 this.ID = ID;  
		 this.vehicleno = vehicleno;
		    this.vehicleModel = vehicleModel;
		    this.vehiclecolor = vehiclecolor;
		    this.vehicletype = vehicletype;
		    this.isRented = isRented;
		    this.vehicleprice = vehicleprice;
		}
	 
	 
	 
	   // Method to add a customer to the customersList
	    public static void addVehicle(Vehicle vehicle) {
	        boolean vehicleExists = false;
	        String newVehicleNo = vehicle.getvehicleno();
	        
	        for (Vehicle existingVehicle : vehicleList) {
	            if (existingVehicle.getvehicleno().equals(newVehicleNo)) {
	            	vehicleExists = true;
	                break;
	            }
	        }
	    	
	    	 if (!vehicleExists) {
	    		 vehicleList.add(vehicle);
//	    	        JOptionPane.showMessageDialog(null, "You CREATED NEW CUSTOMER\n" + customer.getID() + "," +
//	    	                customer.getName() + "," +
//	    	                customer.getEmail() + "," +
//	    	                customer.getAddress() + "," +
//	    	                customer.getPhoneNumber() + "," +
//	    	                customer.getUsername() + "," +
//	    	                customer.getPassword() + "\n", "Enter Car Rental", JOptionPane.INFORMATION_MESSAGE);
//	    	        printCustomerList();
//	    	      
	    	 
	    	    } 
	    	 else {
	    	        JOptionPane.showMessageDialog(null, "Vehicle already exists", "Enter Car Rental", JOptionPane.INFORMATION_MESSAGE);
	    	    }
	    	 saveVehicleToFile(vehicle);
	    	
	    }
	 
	 
	 
	 public static void saveVehicleToFile(Vehicle vehicle) {

	     String filePath = "/Users/macairm/eclipse-workspace/carRental/vehicles.txt";
		 
		      FileOutputStream fos = null;
		 
		      try {
		          File vehiclesFile = new File(filePath);
		          boolean isEmptyFile = !vehiclesFile.exists() || vehiclesFile.length() == 0;
		 
		          fos = new FileOutputStream(vehiclesFile, true);
		 
		          if (isEmptyFile) {
		              String header = "ID,VhicleNo, Color, Model, Type, Price, Isrented\n";
		              fos.write(header.getBytes());
		          }
		 
		          String newLineContent = vehicle.getID() + "," +
		        		  vehicle.getvehicleno() + "," +
		        		  vehicle.getvehiclecolor() + "," +
		        		  vehicle.getvehicleModel() + "," +
		        		  vehicle.getvehicletype() + "," +
		        		  vehicle.getisRented() +  ","+
		        		  vehicle.getvehicleprice() +"\n" ;
		 
		          fos.write(newLineContent.getBytes());
		          System.out.println("Vehicle information added to the file.");
		      } catch (IOException e) {
		          System.out.println("An error occurred: " + e.getMessage());
		      } finally {
		          if (fos != null) {
		              try {
		                  fos.close();
		              } catch (IOException e) {
		                  System.out.println("Error while closing the file: " + e.getMessage());
		              }
		          }
		      }
		 
		 
	 }
	 
	 public static void deleteVehicle(Vehicle vehicle) {
		 	vehicleList.remove(vehicle);
	        String filePath = "/Users/macairm/eclipse-workspace/carRental/vehicles.txt";
	        File customerFile = new File(filePath);

	        try (FileWriter fw = new FileWriter(customerFile);
	             BufferedWriter bw = new BufferedWriter(fw)) {

	            if (!customerFile.exists()) {
	                customerFile.createNewFile();
	            }

	            bw.write("ID,Name,Email,Address,PhoneNumber,Username,Password\n");

	            for (Vehicle v1 : vehicleList) {
	                bw.write(
	                		vehicle.getID() + "," +
	      		        		  vehicle.getvehicleno() + "," +
	      		        		  vehicle.getvehiclecolor() + "," +
	      		        		  vehicle.getvehicleModel() + "," +
	      		        		  vehicle.getvehicletype() + "," +
	      		        		  vehicle.getisRented() + "," +
	      		        		  vehicle.getvehicleprice() + "\n"
	                );
	            }

	            System.out.println("Vehicle removed and file updated successfully.");

	        } catch (IOException e) {
	            System.out.println("An error occurred: " + e.getMessage());
	        }
	    }
	 
	 
	 public static List<Vehicle> getVehicleListFromFile() {
	        List<Vehicle> vehicleList = new ArrayList<>();
	        String filePath = "/Users/macairm/eclipse-workspace/carRental/vehicles.txt";

	        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
	            String line;
	            // Skip the header line
	            br.readLine();

	            while ((line = br.readLine()) != null) {
	                String[] vehicleData = line.split(",");

	                int ID = Integer.parseInt(vehicleData[0]);
	                String vehicleno = vehicleData[1];
	                String vehicleModel = vehicleData[2];
	                String vehiclecolor = vehicleData[3];
	                String vehicletype = vehicleData[4];
	                String isRented = vehicleData[5];
	                String vehicleprice = vehicleData[6];
	                
	                double priceValue = Double.parseDouble(vehicleprice);
	                
	                Vehicle v1 = new Vehicle(ID, vehicleno, vehicleModel, vehiclecolor, vehicletype, isRented,priceValue);
	                vehicleList.add(v1);
	            }
	        } catch (IOException | NumberFormatException e) {
	            e.printStackTrace();
	        }

	        return vehicleList;
	    }
	 
	 public static void getVehicleByID(int ID) {
		 
	 }
	 
	 public static void changeIsRentedByVehicleNo(int vehicleID, String newIsRentedValue) {
		    List<Vehicle> vehicles = Vehicle.getVehicleListFromFile();
//		    String modifiedVehicleNo = vehicleNo.replaceAll("[^a-zA-Z]", "").toLowerCase();
		    Vehicle foundedVehicle = null;

		    for (Vehicle vehicle : vehicles) {
//		        String modifiedCurrentVehicleNo = vehicle.getvehicleno().replaceAll("[^a-zA-Z]", "").toLowerCase();
		        if (vehicleID == vehicle.getID()) {
		            foundedVehicle = vehicle;
		            foundedVehicle.setIsRented(newIsRentedValue);
		            break; // Exit the loop since the vehicle is found
		        }
		    }

		  try {
				 File vehicleFile = new File("/Users/macairm/eclipse-workspace/carRental/vehicles.txt");
					if(!vehicleFile.exists()) {
						vehicleFile.createNewFile();
					}
					FileWriter fw = new FileWriter(vehicleFile.getAbsoluteFile());
					BufferedWriter bw = new BufferedWriter(fw);
					 bw.write("ID,vehicleno,color,model,type,isrented,price/day\n");

					 
					 for (Vehicle v1 : vehicles) {
			                bw.write(
			                		v1.getID() + "," +
			                				v1.getvehicleno() + "," +
			                				v1.getvehiclecolor() + "," +
			                				v1.getvehicleModel() + "," +
			                				v1.getvehicletype() + "," +
			                				v1.getisRented() + "," +
			                				v1.getvehicleprice() + "\n"
			                );
			            }
					
					bw.close();
					fw.close();
					
//	                JOptionPane.showMessageDialog(null, "Vehicle RentedValue Changed", "Car Rental", JOptionPane.INFORMATION_MESSAGE);
	            } catch (IOException ex) {
	                ex.printStackTrace(); 

         }
  	  
		 
	 }
	 
	 public static List<Vehicle> getNotRentedVehicles() {
		    List<Vehicle> vehicles = Vehicle.getVehicleListFromFile();

		    List<Vehicle> notRentedVehicles = new ArrayList<>();

		    for (Vehicle vehicle : vehicles) {
		        if (!vehicle.getisRented().equalsIgnoreCase("yes")) {
		            notRentedVehicles.add(vehicle);
		        }
		    }

		    return notRentedVehicles;
		}

	 public int getID() {
	        return ID;
	    }
	 public String getvehicleno() {
	        return vehicleno;
	    }
	 public String getvehiclecolor() {
	        return vehiclecolor;
	    }
	 public String getvehicleModel() {
	        return vehicleModel;
	    }
	 
	 public String getvehicletype() {
	        return vehicletype;
	    }
	 public double getvehicleprice() {
	        return vehicleprice;
	    }
	 public String getisRented() {
	        return isRented;
	    }
	 public String setIsRented(String isRented) {
		    return this.isRented = isRented;

	 }
	 
}
