package main;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.awt.event.ActionEvent;

public class adminCustomer extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private DefaultTableModel tableModel;


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					adminCustomer frame = new adminCustomer();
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
	public adminCustomer() {
		setTitle("Car Rental System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 542);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(100, 149, 237));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Customers Edit");
		lblNewLabel.setBounds(348, 6, 117, 16);
		contentPane.add(lblNewLabel);
		
		JButton btnNewButton = new JButton("Vehicles");
		btnNewButton.setBounds(16, 58, 117, 29);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new adminVehicle().setVisible(true);
				setVisible(false);
			}
		});
		btnNewButton.setForeground(Color.BLACK);
		btnNewButton.setBackground(Color.GREEN);
		contentPane.add(btnNewButton);
		
		
		JButton btnNewButton_1 = new JButton("Customers");
		btnNewButton_1.setBounds(16, 99, 117, 29);
		btnNewButton_1.setForeground(Color.RED);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Transactions");
		btnNewButton_2.setBounds(16, 140, 117, 29);
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new AdminTransactions().setVisible(true);
				setVisible(false);
			}
		});
		contentPane.add(btnNewButton_2);
		
		JButton btnNewButton_5 = new JButton("Delete");
		btnNewButton_5.setBounds(660, 219, 94, 29);
		btnNewButton_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			     int selectedRow = table.getSelectedRow();

			        if (selectedRow != -1) { 
			            try {
							 tableModel.removeRow(selectedRow);
							 File customerFile = new File("/Users/macairm/eclipse-workspace/carRental/customers.txt");
								if(!customerFile.exists()) {
									customerFile.createNewFile();
								}
								FileWriter fw = new FileWriter(customerFile.getAbsoluteFile());
								BufferedWriter bw = new BufferedWriter(fw);
								 bw.write("ID,name, Email, Address, phoneNo, Username, Password\n");
								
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
			        } else {
			           
			        }
			}
		});
		contentPane.add(btnNewButton_5);
		tableModel = new DefaultTableModel(new Object[] {"ID", "Name", "Email", "Phone no", "Address","Username", "password"},0);
		
	

		 // Read file and populate table
		File customersFile = new File("/Users/macairm/eclipse-workspace/carRental/customers.txt");
		if(customersFile.exists()) {

			 try (BufferedReader br = new BufferedReader(new FileReader("/Users/macairm/eclipse-workspace/carRental/customers.txt"))) {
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
		scrollPane.setBounds(197, 263, 600, 231);
		contentPane.add(scrollPane);
		scrollPane.setViewportView(table);
		// Add a ListSelectionListener to the table
		
	
	
		JButton btnNewButton_7 = new JButton("Logout");
		btnNewButton_7.setBounds(26, 412, 117, 29);
		btnNewButton_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
				new login().setVisible(true);
			}
		});
		contentPane.add(btnNewButton_7);
		
		
		
	}
}
