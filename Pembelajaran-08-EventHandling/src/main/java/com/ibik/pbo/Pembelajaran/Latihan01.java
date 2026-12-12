package com.ibik.pbo.Pembelajaran;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextPane;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Latihan01 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Latihan01 frame = new Latihan01();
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
	public Latihan01() {
		setTitle("Latihan01");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblEmail = new JLabel("Email");
		lblEmail.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblEmail.setBounds(10, 26, 44, 12);
		contentPane.add(lblEmail);
		
		JLabel lblPassword = new JLabel("Password");
		lblPassword.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblPassword.setBounds(10, 73, 64, 12);
		contentPane.add(lblPassword);
		
		JTextPane textEmailinput = new JTextPane();
		textEmailinput.setBounds(104, 26, 182, 18);
		contentPane.add(textEmailinput);
		
		JTextPane textPwinput = new JTextPane();
		textPwinput.setBounds(104, 73, 182, 18);
		contentPane.add(textPwinput);
		
		JCheckBox chckbxPassword = new JCheckBox("Remember Password?");
		chckbxPassword.setBounds(104, 102, 162, 20);
		contentPane.add(chckbxPassword);
		
		JButton btnRegister = new JButton("Register");
		btnRegister.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
			}
		});
		btnRegister.setBounds(104, 142, 86, 20);
		contentPane.add(btnRegister);
		
		JButton btnLogin = new JButton("Login");
		btnLogin.setBounds(200, 142, 86, 20);
		contentPane.add(btnLogin);
		
		btnRegister.addActionListener(e ->{
			new RegisterFrame().setVisible(true);
		});
		
		btnLogin.addActionListener(e ->{
			new Data_Ditemukan().setVisible(true);
	
		});

	}
}
