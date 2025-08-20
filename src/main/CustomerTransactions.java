package main;

import java.awt.EventQueue;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JFormattedTextField;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class CustomerTransactions extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField customerNameTXT;
	private JTable table;
	private DefaultTableModel tableModel;
	private JFormattedTextField orderDateTXT;
	
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CustomerTransactions frame = new CustomerTransactions();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public CustomerTransactions() {
		
		setTitle("Car Rental System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 815, 535);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(100, 149,250));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel_3 = new JLabel("Customer Name:");
		lblNewLabel_3.setBounds(177, 67, 130, 16);
		contentPane.add(lblNewLabel_3);
		
		customerNameTXT = new JTextField();
		customerNameTXT.setColumns(10);
		customerNameTXT.setBounds(177, 95, 130, 26);
		contentPane.add(customerNameTXT);
		
		JLabel lblNewLabel_4_1 = new JLabel("Issue date:");
		lblNewLabel_4_1.setBounds(431, 67, 81, 16);
		contentPane.add(lblNewLabel_4_1);

		
		
		DateFormat dateFormat  = new SimpleDateFormat("dd MM yyyy");
		JFormattedTextField issueDateTXT = new JFormattedTextField(dateFormat);
		issueDateTXT.setName("issueDate");
		issueDateTXT.setValue(new Date());
		issueDateTXT.setBounds(427, 95, 141, 26);
		contentPane.add(issueDateTXT);
		
		JLabel lblNewLabel_4 = new JLabel("Order date:");
		lblNewLabel_4.setBounds(431, 135, 81, 16);
		contentPane.add(lblNewLabel_4);
		
		
		DateFormat dateFormat2  = new SimpleDateFormat("dd MM yyyy");
		JFormattedTextField orderDateTXT = new JFormattedTextField(dateFormat2);
		orderDateTXT.setName("orderDate");
		orderDateTXT.setValue(new Date());
		orderDateTXT.setBounds(431, 163, 141, 26);
		contentPane.add(orderDateTXT);
		
	
		table = new JTable();
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(157, 248, 600, 230);
		contentPane.add(scrollPane);
		scrollPane.setViewportView(table);
	    DefaultTableModel tableModel = new DefaultTableModel(new Object[]{"ID", "Vehicle no.", "Color", "Model", "Type", "IsRented", "Price/day"}, 0);

		try {
		    List<Vehicle> notRentedVehicles = Vehicle.getNotRentedVehicles();
		    // Create a new DefaultTableModel with column names

		    for (Vehicle vehicle : notRentedVehicles) {
		        Object[] rowData = {
		            vehicle.getID(),
		            vehicle.getvehicleno(), 
		            vehicle.getvehiclecolor(),
		            vehicle.getvehicleModel(),
		            vehicle.getvehicletype(),
		            vehicle.getisRented(),
		            vehicle.getvehicleprice()
		   
		        };
		        tableModel.addRow(rowData);
		    }

		    // Set the table model to the JTable
		} catch (Exception e1) {
		    e1.printStackTrace();
		 

			
		}
		   table.setModel(tableModel);
	    

		JButton btnNewButton = new JButton("Order");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String customerName = customerNameTXT.getText().replaceAll("[^a-zA-Z]", "").toLowerCase();
				String issueDate =  issueDateTXT.getText();
				String orderDate = orderDateTXT.getText();
		
				//calculate no of days 
				try {
				    // Parse the date strings    
				    Date issueDateFormat = dateFormat.parse(issueDate);
				    Date orderDateFormat = dateFormat.parse(orderDate);
					//get customer list
					List<Customer> customers =  Customer.getCustomerListFromFile();
					//get vehicles list
					List<Vehicle> vehicles =  Vehicle.getVehicleListFromFile();
				    int selectedRow = table.getSelectedRow();
				    System.out.println("SELECTED ROW:"+ selectedRow);

//				    String vehicleNoStringValue = ((String) tableModel.getValueAt(selectedRow, 1)).replaceAll("[^a-zA-Z]", "").toLowerCase();
//				    int vehicleID= 0;
//				    if (selectedRow >= 0 && tableModel.getRowCount() > 0) {
//				        Object value = tableModel.getValueAt(selectedRow, 0);
//				        if (value != null && value instanceof String) {
//				            vehicleID = Integer.parseInt((String) value);
//				        }
//				    }
				    Object IDValue = tableModel.getValueAt(selectedRow, 0);
				    int vehicleID = (int) IDValue;
//				    int vehicleID = Integer.parseInt((String) tableModel.getValueAt(selectedRow, 0));
				    
				    System.out.println("VEHICLEID FROM SELECTED ROW:"+ vehicleID);
					//founded customer
					Customer foundedcustomer = null;
					//founded vehicle
					Vehicle foundedVehicle = null;
					
					
    
				     
				     ////////////CALCULATE DAYS DIFERRENCE//////////////
				     for (Customer customer : customers) {
						        if (customer.getName().replaceAll("[^a-zA-Z]", "").toLowerCase().equals(customerName)) {	
						        	foundedcustomer = customer; // Assign the found customer to c1      	  
						              break; // Exit the loop since the customer is found    
						        }
					  }
				     

				       
				     for (Vehicle vehicle : vehicles) {
				            if (vehicleID == vehicle.getID()) {
				                foundedVehicle = vehicle;
				                
				                break; // Exit the loop since the vehicle is found
				            }
				          
				        }
						     
				     
				     ////////////CALCULATE DAYS DIFERRENCE//////////////
					 // Calculate the difference in milliseconds
				    long differenceInMilliseconds = Math.abs(orderDateFormat.getTime() - issueDateFormat.getTime());
				    // Convert milliseconds to days
				    long differenceInDays = differenceInMilliseconds / (1000 * 60 * 60 * 24);
				     
				    
				     ////////////CALCULATE TOTAL PRICE FOR DAYS//////////////
				    double vehiclePrice = foundedVehicle.getvehicleprice();
				    double TotalPriceForDays = vehiclePrice * differenceInDays;
				    
				    
				     ////////////CHANGE RENTED VALUE IN VEHICLES LIST AND SAVE IN VEHICLES FILE//////////////
				     //change is rented for vehicle
				     Vehicle.changeIsRentedByVehicleNo(vehicleID, "Yes");
				     //remove this car from table
				     tableModel.removeRow(selectedRow);
				    
				    
//				    System.out.println("Vehicel Price: " + vehiclePrice);
//				    System.out.println("Difference in days: " + differenceInDays);
//				    System.out.println("Total Price For days: " + TotalPriceForDays);
		  
				     ////////////REPORT GENERATION AND SAVING IN REPORTS FILE//////////////  
						 if (foundedcustomer != null && foundedVehicle!= null) {
					 Random random = new Random();
					 int maxValue = 5000; 
				   
					 int ID = random.nextInt(maxValue) + 1;  // Generating positive random integer
					 String filePath = "/Users/macairm/eclipse-workspace/carRental/reports.txt";
			          FileOutputStream fos = null;
						try {
							
					                File reportsFile = new File(filePath);
					                boolean isEmptyFile = !reportsFile.exists() || reportsFile.length() == 0;

					                fos = new FileOutputStream(reportsFile, true);

					                if (isEmptyFile) {
					                    String header = "ID, CustomerID, CustomerName, CustomerPhoneNo, CustomerAddress, CustomerMail, VehicleID, VehicleNo, VehıclePrice/day, IssueDate, OrderDate, Total Days, TotalPrice\n";
					                    fos.write(header.getBytes());
					                }
					                
					                
					                String currencySymbol = "\u20BA";
									 String newLineContent = String.format("%d,%d,%s,%s,%s,%s,%d,%s,%.2f,%s,%s,%d,%s\n",
									         ID,
									         foundedcustomer.getID(),
									         foundedcustomer.getName(),
									         foundedcustomer.getPhoneNumber(),
									         foundedcustomer.getAddress(),
									         foundedcustomer.getEmail(),
									         foundedVehicle.getID(),
									         foundedVehicle.getvehicleno(),
									         foundedVehicle.getvehicleprice(),
									         issueDate,
									         orderDate,
									         differenceInDays,
									         currencySymbol + TotalPriceForDays);

					              

					                fos.write(newLineContent.getBytes());
									JOptionPane.showMessageDialog(null, "You ordered a vehicle:\n" + 
									"VehiclePrice/day:" + foundedVehicle.getvehicleprice() + "\n" +
									"Total Number Of days:" + differenceInDays + "\n"+
									"Total Price for the rented days:" + currencySymbol + TotalPriceForDays+ "\n"
									,"Enter Car Rental" , JOptionPane.INFORMATION_MESSAGE);
					            } catch (IOException e1) {
					                System.out.println("An error occurred: " + e1.getMessage());
					            } finally {
					                if (fos != null) {
					                    try {
					                        fos.close();
					                    } catch (IOException e1) {
					                        System.out.println("Error while closing the file: " + e1.getMessage());
					                    }
					                }
					            }
					    }
					

				 
				} catch (ParseException e1) {
				    e1.printStackTrace();
				    // Handle parsing exceptions
				}
				
			}
		});
		btnNewButton.setBounds(561, 209, 117, 29);
		contentPane.add(btnNewButton);
		
		JLabel lblNewLabel_2 = new JLabel("Avaliable Vehicles:");
		lblNewLabel_2.setBounds(158, 220, 146, 16);
		contentPane.add(lblNewLabel_2);

		
		
		
		JButton btnNewButton_7 = new JButton("Logout");
		btnNewButton_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
				new login().setVisible(true);
			}
		});
		btnNewButton_7.setBounds(28, 420, 117, 29);
		contentPane.add(btnNewButton_7);
	
		
		JLabel lblNewLabel = new JLabel("order a car for rental");
		lblNewLabel.setBounds(298, 19, 214, 16);
		contentPane.add(lblNewLabel);
	}
}
