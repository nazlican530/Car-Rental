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

public class Customer extends User {

    private String address;
    private String phoneNumber;
    private static List<Customer> customersList = getCustomerListFromFile();

    public Customer(int ID, String name, String email, String address, String phoneNumber, String username, String password) {
        super(ID, name, email, username, password);
        this.address = address;
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    
   
    	

    // Method to add a customer to the customersList
    public static void addCustomer(Customer customer) {
        boolean customerExists = false;
        String newUsername = customer.getUsername();
        
        for (Customer existingCustomer : customersList) {
            if (existingCustomer.getUsername().equals(newUsername)) {
                customerExists = true;
                break;
            }
        }
    	
    	 if (!customerExists) {
    	        customersList.add(customer);
//    	        JOptionPane.showMessageDialog(null, "You CREATED NEW CUSTOMER\n" + customer.getID() + "," +
//    	                customer.getName() + "," +
//    	                customer.getEmail() + "," +
//    	                customer.getAddress() + "," +
//    	                customer.getPhoneNumber() + "," +
//    	                customer.getUsername() + "," +
//    	                customer.getPassword() + "\n", "Enter Car Rental", JOptionPane.INFORMATION_MESSAGE);
//    	        printCustomerList();
//    	      
    	 
    	    } 
    	 else {
    	        JOptionPane.showMessageDialog(null, "Customer already exists", "Enter Car Rental", JOptionPane.INFORMATION_MESSAGE);
    	    }
    	  saveCustomerToFile(customer);
    	  printCustomerList();
    }
    
    

    public static void saveCustomerToFile(Customer customer) {
        String filePath = "/Users/macairm/eclipse-workspace/carRental/customers.txt";

            FileOutputStream fos = null;

            try {
                File customerFile = new File(filePath);
                boolean isEmptyFile = !customerFile.exists() || customerFile.length() == 0;

                fos = new FileOutputStream(customerFile, true);

                if (isEmptyFile) {
                    String header = "ID,Name,Email,Address,PhoneNumber,Username,Password\n";
                    fos.write(header.getBytes());
                }

                String newLineContent = customer.getID() + "," +
                                        customer.getName() + "," +
                                        customer.getEmail() + "," +
                                        customer.getAddress() + "," +
                                        customer.getPhoneNumber() + "," +
                                        customer.getUsername() + "," +
                                        customer.getPassword() + "\n";

                fos.write(newLineContent.getBytes());
                System.out.println("Customer information added to the file.");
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

    // Method to remove a customer from the customersList
    public static void removeCustomer(Customer customer) {
    	
    	List<Customer> customersList = getCustomerListFromFile();
    	customersList.remove(customer);
// 	   System.out.println("list after deletion");
//
//    	 for (Customer c1 : customersList) {
//        	   System.out.println(
//        			   c1.getID() + "\t" +
//        					   c1.getName() + "\t" +
//        					   c1.getEmail() + "\t" +
//        					   c1.getAddress() + "\t" +
//        					   c1.getPhoneNumber() + "\t" +
//        					   c1.getUsername() + "\t" +
//        					   c1.getPassword()
//               ); }
        String filePath = "/Users/macairm/eclipse-workspace/carRental/customers.txt";
        File customerFile = new File(filePath);

        try (FileWriter fw = new FileWriter(customerFile);
             BufferedWriter bw = new BufferedWriter(fw)) {

            if (!customerFile.exists()) {
                customerFile.createNewFile();
            }

            bw.write("ID,Name,Email,Address,PhoneNumber,Username,Password\n");

            for (Customer c1 : customersList) {
                bw.write(
                        c1.getID() + "," +
                                c1.getName() + "," +
                                c1.getEmail() + "," +
                                c1.getAddress() + "," +
                                c1.getPhoneNumber() + "," +
                                c1.getUsername() + "," +
                                c1.getPassword() + "\n"
                );
            }

            System.out.println("Customer removed from list.");

        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    // Getter methods to access the list of customers
    public static List<Customer> getCustomersList() {
        return customersList;
    }
    
    public static List<Customer> getCustomerListFromFile() {
        List<Customer> customersList = new ArrayList<>();
        String filePath = "/Users/macairm/eclipse-workspace/carRental/customers.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            // Skip the header line
            br.readLine();

            while ((line = br.readLine()) != null) {
                String[] customerData = line.split(",");

                int ID = Integer.parseInt(customerData[0]);
                String name = customerData[1];
                String email = customerData[2];
                String address = customerData[3];
                String phoneNumber = customerData[4];
                String username = customerData[5];
                String password = customerData[6];

                Customer customer = new Customer(ID, name, email, address, phoneNumber, username, password);
                customersList.add(customer);
            }
        } catch (IOException | NumberFormatException e) {
            e.printStackTrace();
        }

        return customersList;
    }

    
    
    public static void printCustomerList() {
    	 for (Customer customer : customersList) {
      	   System.out.println(
                     customer.getID() + "\t" +
                             customer.getName() + "\t" +
                             customer.getEmail() + "\t" +
                             customer.getAddress() + "\t" +
                             customer.getPhoneNumber() + "\t" +
                             customer.getUsername() + "\t" +
                             customer.getPassword()
             ); }
		
       
    }
    
}