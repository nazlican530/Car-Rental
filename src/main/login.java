package main;


import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
public class login extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField usernameTxt;
	private JPasswordField passwordField;

	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					login frame = new login();
					frame.setVisible(true);

				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	
	
	
	public login() {

		
		
		List<Admin> AdminsList = new ArrayList<>();
		AdminsList.add(new Admin(123, "nazlican", "nazli@gmail", "nazli1", "123"));
		AdminsList.add(new Admin(123,"nazlican2", "nazli2@gmail", "nazli2", "123"));
		
		setTitle("Car Rental System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 601, 400);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Username");
		lblNewLabel.setBounds(42, 52, 110, 16);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Password");
		lblNewLabel_1.setBounds(42, 123, 61, 16);
		contentPane.add(lblNewLabel_1);
		

		
		usernameTxt = new JTextField();
		usernameTxt.setBounds(42, 70, 170, 26);
		contentPane.add(usernameTxt);
		usernameTxt.setColumns(10);

		JButton btnRegister = new JButton("Register");
		btnRegister.setBounds(42, 271, 117, 29);
		btnRegister.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 new registerCustomer().setVisible(true);
                 setVisible(false);
			}
		});
		contentPane.add(btnRegister);
		
		
		passwordField = new JPasswordField();
		passwordField.setBounds(42, 154, 170, 26);
		contentPane.add(passwordField);
		

		
		
		JButton btnNewButton = new JButton("Login");
		btnNewButton.setBounds(42, 312, 117, 29);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String username = usernameTxt.getText();
				String password =  new String (passwordField.getPassword());
				
	       	   System.out.println("new line");
	       	   List<Customer> customerList =	Customer.getCustomerListFromFile();
				
				 if (!username.isEmpty() && !password.isEmpty()) {
			            boolean isLoggedIn = false;
			            // Check among customers
			            for (Customer customer : customerList) {
			                if (username.equals(customer.getUsername()) && password.equals(customer.getPassword())) {
			                	
			                    new CustomerTransactions().setVisible(true);
			                    setVisible(false);
			                    isLoggedIn = true;
			                    break;
			                }
			            }

			            // If not found among customers, check among admins
			            if (!isLoggedIn) {
			                for (Admin admin : AdminsList) {
			                    if (username.equals(admin.getUsername()) && password.equals(admin.getPassword())) {
			                        new adminVehicle().setVisible(true);
			                        setVisible(false);
			                        isLoggedIn = true;
			                        break;
			                    }
			                }
			            }

			            if (!isLoggedIn) {
			                JOptionPane.showMessageDialog(null, "NOT CORRECT USERNAME OR PASSWORD", "Enter Car Rental", JOptionPane.INFORMATION_MESSAGE);
			            }
			        } else {
			            JOptionPane.showMessageDialog(null, "Please enter correct username & password", "Enter Car Rental", JOptionPane.INFORMATION_MESSAGE);
			        }
			    
			}
		});
		contentPane.add(btnNewButton);
		
		
		JButton btnBackToMain = new JButton("Back To Main");
		btnBackToMain.setBounds(171, 276, 117, 29);
		btnBackToMain.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 new SplashScreen().setVisible(true);
                 setVisible(false);
			}
		});
		contentPane.add(btnBackToMain);
		
		JLabel lblNewLabel_2 = new JLabel("New label");
		lblNewLabel_2.setIcon(new ImageIcon("/Users/macairm/eclipse-workspace/carRental/Görüntü 1.jpg"));
		lblNewLabel_2.setBounds(0, 0, 601, 372);
		contentPane.add(lblNewLabel_2);
	
	}
}
