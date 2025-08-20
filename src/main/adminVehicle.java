package main;


import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.EventQueue;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.NumberFormatter;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Random;


import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.Color;
import javax.swing.JFormattedTextField;





public class adminVehicle extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField vehicleNoTXT;
	private JTextField colorTXT;
	private JTextField modelTXT;
	private JTable table;
	private DefaultTableModel tableModel;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					adminVehicle frame = new adminVehicle();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	
	public static int[] addX(int n, int arr[], int x) 
	   { 
	       int i; 
	   
	      
	       int newarr[] = new int[n + 1]; 
	   
	     
	       for (i = 0; i < n; i++) 
	           newarr[i] = arr[i]; 
	   
	       newarr[n] = x; 
	   
	       return newarr; 
	   } 

	/**
	 * Create the frame.
	 */
	public adminVehicle() {
		setTitle("Car Rental System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 773, 542);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(100, 149, 237));
		contentPane.setForeground(new Color(245, 245, 245));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Vehicle Edit");
		lblNewLabel.setBounds(349, 6, 88, 16);
		contentPane.add(lblNewLabel);
		
		JButton btnNewButton = new JButton("Vehicles");
		btnNewButton.setForeground(Color.RED);
		btnNewButton.setBackground(Color.GREEN);
		btnNewButton.setBounds(16, 58, 117, 29);
		contentPane.add(btnNewButton);
		
		
		JButton btnNewButton_1 = new JButton("Customers");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new adminCustomer().setVisible(true);
				setVisible(false);
			}
			
		});
		btnNewButton_1.setBounds(16, 99, 117, 29);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Transactions");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				new AdminTransactions().setVisible(true);
				setVisible(false);
			}
		});
		btnNewButton_2.setBounds(16, 140, 117, 29);
		contentPane.add(btnNewButton_2);
		
		JLabel lblNewLabel_1 = new JLabel("Vehicle no:");
		lblNewLabel_1.setBounds(197, 58, 117, 16);
		contentPane.add(lblNewLabel_1);
		
		vehicleNoTXT = new JTextField();
		vehicleNoTXT.setBounds(197, 75, 130, 26);
		contentPane.add(vehicleNoTXT);
		vehicleNoTXT.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Color:");
		lblNewLabel_2.setBounds(197, 104, 61, 16);
		contentPane.add(lblNewLabel_2);
		
		colorTXT = new JTextField();
		colorTXT.setBounds(197, 124, 130, 26);
		contentPane.add(colorTXT);
		colorTXT.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("Model:");
		lblNewLabel_3.setBounds(197, 153, 61, 16);
		contentPane.add(lblNewLabel_3);
		
		modelTXT = new JTextField();
		modelTXT.setBounds(197, 181, 130, 26);
		contentPane.add(modelTXT);
		modelTXT.setColumns(10);
		
		JLabel lblNewLabel_4 = new JLabel("Type:");
		lblNewLabel_4.setBounds(390, 58, 61, 16);
		contentPane.add(lblNewLabel_4);
		
		JComboBox TypeCB = new JComboBox();
		TypeCB.setBounds(390, 76, 94, 27);
		TypeCB.addItem("Car");
		TypeCB.addItem("Van");
		TypeCB.addItem("Bus");
		contentPane.add(TypeCB);
		
		JLabel lblNewLabel_5 = new JLabel("IsRented");
		lblNewLabel_5.setBounds(390, 104, 61, 16);
		contentPane.add(lblNewLabel_5);
		
//		String[] options = {"No", "Yes"};
	    JComboBox<String> IsRentedCB = new JComboBox();
		IsRentedCB.setBounds(390, 125, 94, 27);
		IsRentedCB.addItem("Yes");
		IsRentedCB.addItem("No");
		contentPane.add(IsRentedCB);
		
		
		
		NumberFormat amountFormat = NumberFormat.getCurrencyInstance();
		NumberFormatter formatter  = new NumberFormatter(amountFormat);
		formatter.setMinimum(0.0);
		formatter.setMaximum(1000000.0);
		amountFormat.setGroupingUsed(true);

		JFormattedTextField priceTXT = new JFormattedTextField(formatter);
		priceTXT.setName("price");
		priceTXT.setValue(0);
		priceTXT.setBounds(400, 181, 141, 26);
		contentPane.add(priceTXT);
	
		
		tableModel = new DefaultTableModel(new Object[] {"ID", "Vehicle no.", "Color", "Model", "Type","IsRented","Price/day"},0);

		 // Read file and populate table
		File vehicleFile = new File("/Users/macairm/eclipse-workspace/carRental/vehicles.txt");
		if(vehicleFile.exists()) {

			 try (BufferedReader br = new BufferedReader(new FileReader("/Users/macairm/eclipse-workspace/carRental/vehicles.txt"))) {
		            String line;
		            boolean firstLine = true;

		    		tableModel = new DefaultTableModel(new Object[] {},0);
		            while ((line = br.readLine()) != null) {
		                String[] data = line.split(",");
		                if (firstLine) {
		                    // Set headers from the first line
		                    for (String header : data) {
		                    	tableModel.addColumn(header.trim());
		                    }
		                    firstLine = false;
		                } else {
		                    // Add data to the table
		                	tableModel.addRow(data);
		                }
		            }
		        } catch (IOException e) {
		            e.printStackTrace();
		        }
		}
		table = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(197, 263, 556, 231);
		contentPane.add(scrollPane);
		scrollPane.setViewportView(table);
		table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
		    @Override
		    public void valueChanged(ListSelectionEvent e) {
		        if (!e.getValueIsAdjusting()) { // To avoid multiple events
		            int selectedRow = table.getSelectedRow();
		            if (selectedRow >= 0 && selectedRow < table.getRowCount()) {
		            	vehicleNoTXT.setText((String) tableModel.getValueAt(selectedRow, 1));
		            	colorTXT.setText((String) tableModel.getValueAt(selectedRow, 2));
		            	modelTXT.setText((String) tableModel.getValueAt(selectedRow, 3));
		            	TypeCB.setSelectedItem((String) tableModel.getValueAt(selectedRow, 4));
		            	IsRentedCB.setSelectedItem((String) tableModel.getValueAt(selectedRow, 5));
		             	priceTXT.setText((String) tableModel.getValueAt(selectedRow, 6));

		            }
		        }
		    }
		});
		
		
		JButton btnNewButton_4 = new JButton("Update");
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				int selectedRow = table.getSelectedRow();
				String vehicleNumber = vehicleNoTXT.getText();
				String vehicleColor = colorTXT.getText();
				String vehicleModel = modelTXT.getText();
				String vehicleType = TypeCB.getSelectedItem().toString();
				String vehicleIsRented = IsRentedCB.getSelectedItem().toString();
				String price = priceTXT.getText();
				
		        try {
		            if (selectedRow != -1) {
		            	tableModel.setValueAt(vehicleNumber, selectedRow, 1); 
		             	tableModel.setValueAt(vehicleColor, selectedRow, 2);
		             	tableModel.setValueAt(vehicleModel, selectedRow, 3);
		             	tableModel.setValueAt(vehicleType, selectedRow, 4);
		             	tableModel.setValueAt(vehicleIsRented, selectedRow, 5);
		             	tableModel.setValueAt(price, selectedRow, 6);
		            	
		            }
		            
		            File vehicleFile = new File("/Users/macairm/eclipse-workspace/carRental/vehicles.txt");
					if(!vehicleFile.exists()) {
						vehicleFile.createNewFile();
					}
					FileWriter fw = new FileWriter(vehicleFile.getAbsoluteFile());
					BufferedWriter bw = new BufferedWriter(fw);
					 bw.write("ID,vehicleno,color,model,type,isrented,price/day\n");
					
					for(int i=0; i<table.getRowCount(); i++) {
						for(int j=0; j<table.getColumnCount(); j++) {
							Object value = table.getModel().getValueAt(i, j);
					        String stringValue = (value == null) ? "" : value.toString(); // Convert Object to String
					        
					        bw.write(stringValue + ",");
						}
						  bw.write("\n");
					}
					
					bw.close();
					fw.close();
					
					JOptionPane.showMessageDialog(null, "You changed vehicle at" + selectedRow + " :" ,"Enter Car Rental" , JOptionPane.INFORMATION_MESSAGE);
		            

					
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		});
		btnNewButton_4.setBounds(273, 222, 94, 29);
		contentPane.add(btnNewButton_4);
		
		JButton btnNewButton_5 = new JButton("Delete");
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			     int selectedRow = table.getSelectedRow() ;

			        if (selectedRow != -1) { 
			          
						 try {
							 tableModel.removeRow(selectedRow);
							 File vehicleFile = new File("/Users/macairm/eclipse-workspace/carRental/vehicles.txt");
								if(!vehicleFile.exists()) {
									vehicleFile.createNewFile();
								}
								FileWriter fw = new FileWriter(vehicleFile.getAbsoluteFile());
								BufferedWriter bw = new BufferedWriter(fw);
								 bw.write("ID,vehicleno,color,model,type,isrented,price/day\n");
								
								for(int i=0; i<table.getRowCount(); i++) {
									for(int j=0; j<table.getColumnCount(); j++) {
										Object value = table.getModel().getValueAt(i, j);
								        String stringValue = (value == null) ? "" : value.toString(); // Convert Object to String
								        
								        bw.write(stringValue + ",");
									}
									  bw.write("\n");
								}
								
								bw.close();
								fw.close();
								
				                JOptionPane.showMessageDialog(null, "Vehicle deleted the "+ (selectedRow+1)+ " ", "Car Rental", JOptionPane.INFORMATION_MESSAGE);
				            } catch (IOException ex) {
				                ex.printStackTrace();
					 
		
			            }
			        }
			    
			           
			            		
		
			}
		});
		btnNewButton_5.setBounds(361, 222, 94, 29);
		contentPane.add(btnNewButton_5);
		
		JButton btnNewButton_6 = new JButton("Clear");
		btnNewButton_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			vehicleNoTXT.setText("");
			colorTXT.setText("");
			modelTXT.setText("");
			TypeCB.setSelectedIndex(0); 
			IsRentedCB.setSelectedIndex(0); 
			priceTXT.setText("");
			}
		});
		
		btnNewButton_6.setBounds(449, 222, 98, 29);
		contentPane.add(btnNewButton_6);
		
		
		JButton btnNewButton_7 = new JButton("Logout");
		btnNewButton_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
				new login().setVisible(true);
			}
		});
		btnNewButton_7.setBounds(26, 412, 117, 29);
		contentPane.add(btnNewButton_7);
		
	

		
		
		
		JButton btnNewButton_3 = new JButton("Add");
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
				
				String vehicleNumber = vehicleNoTXT.getText();
				String vehicleColor = colorTXT.getText();
				String vehicleModel = modelTXT.getText();
				String vehicleType = TypeCB.getSelectedItem().toString();
				String vehicleIsRented = IsRentedCB.getSelectedItem().toString();
				String price = priceTXT.getText().replaceAll("[^\\d.,]", "").replace(",", ".");
				

				
				Random random = new Random();
				int maxValue = 5000; 
		        int ID = random.nextInt(maxValue) + 1; // Generating positive random integer
		      
		        double priceValue = Double.parseDouble(price); // Convert String price to a double (assuming price is a decimal value)
		        tableModel.addRow(new Object[]{ID,vehicleNumber,vehicleColor,vehicleModel,vehicleType, vehicleIsRented,price});		
		        Vehicle v1  = new Vehicle(ID,vehicleNumber,vehicleColor,vehicleModel,vehicleType, vehicleIsRented,priceValue);
		        Vehicle.saveVehicleToFile(v1);
		        
			}
		});
		btnNewButton_3.setBounds(197, 222, 81, 29);
		contentPane.add(btnNewButton_3);
		
		JLabel lblNewLabel_3_1 = new JLabel("Price Per Day:");
		lblNewLabel_3_1.setBounds(400, 153, 130, 16);
		contentPane.add(lblNewLabel_3_1);
		
		
		
		
		
	}
}
