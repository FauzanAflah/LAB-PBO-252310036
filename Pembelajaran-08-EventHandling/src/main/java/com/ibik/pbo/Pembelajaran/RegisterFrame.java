package com.ibik.pbo.Pembelajaran;

import java.awt.EventQueue;
import java.util.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class RegisterFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textFullname;
	private JTextField textEmail;
	private JTextField textPhone;
	private JRadioButton rbMale, rbFemale;
	private JComboBox<String> cbCitizenship;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					RegisterFrame frame = new RegisterFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public RegisterFrame() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblFullname = new JLabel("Fullname");
		lblFullname.setBounds(10, 21, 70, 12);
		contentPane.add(lblFullname);

		JLabel lblEmail = new JLabel("Email");
		lblEmail.setBounds(10, 59, 48, 12);
		contentPane.add(lblEmail);

		JLabel lblPhone = new JLabel("Phone");
		lblPhone.setBounds(10, 99, 48, 12);
		contentPane.add(lblPhone);

		JLabel lblGender = new JLabel("Gender");
		lblGender.setBounds(10, 144, 48, 12);
		contentPane.add(lblGender);

		JLabel lblCitizenship = new JLabel("Citizenship");
		lblCitizenship.setBounds(10, 187, 84, 12);
		contentPane.add(lblCitizenship);

		textFullname = new JTextField();
		textFullname.setBounds(95, 18, 146, 18);
		contentPane.add(textFullname);
		textFullname.setColumns(10);

		textEmail = new JTextField();
		textEmail.setColumns(10);
		textEmail.setBounds(95, 56, 146, 18);
		contentPane.add(textEmail);

		textPhone = new JTextField();
		textPhone.setColumns(10);
		textPhone.setBounds(95, 99, 146, 18);
		contentPane.add(textPhone);

		rbMale = new JRadioButton("Male", true);
		rbMale.setBounds(95, 140, 92, 20);
		contentPane.add(rbMale);

		rbFemale = new JRadioButton("Female");
		rbFemale.setBounds(189, 140, 92, 20);
		contentPane.add(rbFemale);

		ButtonGroup bg = new ButtonGroup();
		bg.add(rbMale);
		bg.add(rbFemale);

		cbCitizenship = new JComboBox<>();
		cbCitizenship.setBounds(95, 184, 146, 18);
		contentPane.add(cbCitizenship);

		List<String> daftar = new ArrayList<>();
		for (String kode : Locale.getISOCountries()) {
			daftar.add(new Locale("", kode).getDisplayCountry(new Locale("id")));
		}
		Collections.sort(daftar);
		daftar.forEach(cbCitizenship::addItem);
		cbCitizenship.setSelectedItem("Indonesia");

		JButton btnSubmit = new JButton("Submit");
		btnSubmit.setBounds(129, 216, 84, 26);
		contentPane.add(btnSubmit);

		btnSubmit.addActionListener(e -> {
			String gender = rbMale.isSelected() ? "Male" : "Female";
			String hasil = "Data anda adalah:\n"
					+ "\nFullname: " + textFullname.getText()
					+ "\nEmail: " + textEmail.getText()
					+ "\nPhone: " + textPhone.getText()
					+ "\nGender: " + gender
					+ "\nCitizenship: " + cbCitizenship.getSelectedItem();

			JOptionPane.showMessageDialog(this, hasil);

			new Latihan01().setVisible(true);
			dispose();
		});
	}
}