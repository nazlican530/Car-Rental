package main;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JFormattedTextField;
import java.awt.SystemColor;
import java.awt.Color;


public class registerCustomer extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField nameTXT;
	private JTextField emailTXT;
	private JTextField phoneTXT;
	private JTextField addressTXT;
	private JTextField usernameTXT;
	private JPasswordField passwordTXT;
	private JButton btnBackToLogin;
	private JButton btnNewButton_2;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					registerCustomer frame = new registerCustomer();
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
    String filePath = "path/to/your/file.txt";
	private JLabel lblNewLabel;

	public registerCustomer() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 700, 470);
		contentPane = new JPanel();
		contentPane.setBackground(SystemColor.menu);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Name:");
		lblNewLabel_1.setBounds(53, 60, 68, 16);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Email:");
		lblNewLabel_2.setBounds(53, 115, 61, 16);
		contentPane.add(lblNewLabel_2);
		
		nameTXT = new JTextField();
		nameTXT.setBackground(Color.WHITE);
		nameTXT.setBounds(53, 77, 130, 26);
		nameTXT.setColumns(10);
		contentPane.add(nameTXT);
		
		emailTXT = new JTextField();
		emailTXT.setBounds(53, 142, 130, 26);
		emailTXT.setColumns(10);
		contentPane.add(emailTXT);
		
		JLabel lblNewLabel_3 = new JLabel("Phone No:");
		lblNewLabel_3.setBounds(277, 60, 81, 16);
		contentPane.add(lblNewLabel_3);
		
		phoneTXT = new JTextField();
		phoneTXT.setBounds(277, 77, 130, 26);
		phoneTXT.setColumns(10);
		contentPane.add(phoneTXT);
		
		JLabel lblNewLabel_3_1 = new JLabel("Address:");
		lblNewLabel_3_1.setBounds(277, 115, 61, 16);
		contentPane.add(lblNewLabel_3_1);
		
		addressTXT = new JTextField();
		addressTXT.setBounds(277, 142, 130, 26);
		addressTXT.setColumns(10);
		contentPane.add(addressTXT);
		
		JLabel lblNewLabel_2_1 = new JLabel("Username:");
		lblNewLabel_2_1.setBounds(53, 197, 109, 16);
		contentPane.add(lblNewLabel_2_1);
		
		usernameTXT = new JTextField();
		usernameTXT.setBounds(53, 224, 130, 26);
		usernameTXT.setColumns(10);
		contentPane.add(usernameTXT);
		
		JLabel lblNewLabel_2_1_1 = new JLabel("Password:");
		lblNewLabel_2_1_1.setBounds(277, 197, 109, 16);
		contentPane.add(lblNewLabel_2_1_1);
		
		passwordTXT = new JPasswordField();
		passwordTXT.setBounds(277, 224, 130, 26);
		contentPane.add(passwordTXT);
		
		JButton btnNewButton = new JButton("Register");
		btnNewButton.setBounds(173, 323, 117, 29);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String name = nameTXT.getText();
				String mail = emailTXT.getText();
				String phone = phoneTXT.getText();
				String address = addressTXT.getText();
				String username = usernameTXT.getText();
				String password =  new String (passwordTXT.getPassword());
				
				
				 Random random = new Random();
				 int maxValue = 5000; 
			   
		        int ID = random.nextInt(maxValue) + 1;  // Generating positive random integer


				   
				   
				Customer c1 = new Customer(ID,name, mail, address, phone, username,password);
				Customer.addCustomer(c1);
    	        JOptionPane.showMessageDialog(null, "You CREATED NEW CUSTOMER\n" + c1.getID() + "," +
    	        		c1.getName() + "," +
    	        		c1.getEmail() + "," +
    	        		c1.getAddress() + "," +
    	        		c1.getPhoneNumber() + "," +
    	        		c1.getUsername() + "," +
    	        		c1.getPassword() + "\n", "Enter Car Rental", JOptionPane.INFORMATION_MESSAGE);
				
			}
		});
		contentPane.add(btnNewButton);
		
		btnBackToLogin = new JButton("Back to Login");
		btnBackToLogin.setBounds(173, 353, 117, 29);
		btnBackToLogin.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				 new login().setVisible(true);
                setVisible(false);
			}
		});
		contentPane.add(btnBackToLogin);
		
		btnNewButton_2 = new JButton("Back to Main");
		btnNewButton_2.setBounds(173, 393, 117, 29);
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				 new SplashScreen().setVisible(true);
                 setVisible(false);
			}
		});
		contentPane.add(btnNewButton_2);
		
		lblNewLabel = new JLabel("New label");
		lblNewLabel.setIcon(new ImageIcon("/Users/macairm/eclipse-workspace/carRental/Görüntü.jpg"));
		lblNewLabel.setBounds(0, -138, 705, 657);
		contentPane.add(lblNewLabel);
	}
}
