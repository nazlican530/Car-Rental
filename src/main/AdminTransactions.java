package main;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.NumberFormatter;
import javax.swing.JFormattedTextField;

public class AdminTransactions extends JFrame {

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
					AdminTransactions frame = new AdminTransactions();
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
	public AdminTransactions() {
		setTitle("Car Rental System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 542);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(100, 149, 237));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Transaction Edit");
		lblNewLabel.setBounds(334, 6, 117, 16);
		contentPane.add(lblNewLabel);
		
		JButton btnNewButton = new JButton("Vehicles");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new adminVehicle().setVisible(true);
				setVisible(false);
			}
		});
		btnNewButton.setForeground(Color.BLACK);
		btnNewButton.setBounds(16, 58, 117, 29);
		contentPane.add(btnNewButton);
		
		
		JButton btnNewButton_1 = new JButton("Customers");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new adminCustomer().setVisible(true);
				setVisible(false);
			}
		});
		btnNewButton_1.setForeground(Color.BLACK);
		btnNewButton_1.setBounds(16, 99, 117, 29);
		contentPane.add(btnNewButton_1);
		
		JButton btnNewButton_2 = new JButton("Transactions");
		btnNewButton_2.setForeground(Color.RED);
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton_2.setBounds(16, 140, 117, 29);
		contentPane.add(btnNewButton_2);
		
		NumberFormat amountFormat = NumberFormat.getCurrencyInstance();
		NumberFormatter formatter  = new NumberFormatter(amountFormat);
		formatter.setMinimum(0.0);
		formatter.setMaximum(1000000.0);
		
		DateFormat dateFormat  = new SimpleDateFormat("dd mm yyyy");
		
		
		DateFormat dateFormat2  = new SimpleDateFormat("dd mm yyyy");
		
	

		
		
		tableModel = new DefaultTableModel(new Object[] {"ID, CustomerID, CustomerName, CustomerPhoneNo, CustomerAddress, CustomerMail, VehicleID, VehicleNo, VehıclePrice/day, IssueDate, OrderDate, Total Days, TotalPrice"},0);

		 // Read file and populate table
		File reportsFile = new File("/Users/macairm/eclipse-workspace/carRental/reports.txt");
		if(reportsFile.exists()) {

			 try (BufferedReader br = new BufferedReader(new FileReader("/Users/macairm/eclipse-workspace/carRental/reports.txt"))) {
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
		
		JButton btnNewButton_7 = new JButton("Logout");
		btnNewButton_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
				new login().setVisible(true);
			}
		});
		btnNewButton_7.setBounds(26, 412, 117, 29);
		contentPane.add(btnNewButton_7);
		
		JLabel lblNewLabel_1 = new JLabel("GENERATE REPORT");
		lblNewLabel_1.setBounds(388, 231, 158, 21);
		contentPane.add(lblNewLabel_1);
		
	
		
	}
}
