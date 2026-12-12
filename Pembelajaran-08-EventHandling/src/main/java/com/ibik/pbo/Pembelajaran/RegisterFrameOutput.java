package com.ibik.pbo.Pembelajaran;

import java.util.*;
import javax.swing.*;

public class RegisterFrameOutput extends JFrame {

    private JPanel contentPane;
    private JTextField txtFullname, txtEmail, txtPhone;
    private JRadioButton rbMale, rbFemale;
    private JComboBox<String> cbCitizenship;

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new RegisterFrameOutput().setVisible(true));
    }

    public RegisterFrameOutput() {
        setTitle("Register");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 400, 330);

        contentPane = new JPanel();
        contentPane.setLayout(null); 
        setContentPane(contentPane);


       
        String[] labels = {"Fullname", "Email", "Phone", "Gender", "Citizenship"};
        for (int i = 0; i < labels.length; i++) {
            JLabel lbl = new JLabel(labels[i]);
            lbl.setBounds(20, 20 + i * 40, 100, 25);
            contentPane.add(lbl);
        }


        txtFullname = new JTextField();
        txtFullname.setBounds(130, 20, 230, 25);
        contentPane.add(txtFullname);

        txtEmail = new JTextField();
        txtEmail.setBounds(130, 60, 230, 25);
        contentPane.add(txtEmail);

        txtPhone = new JTextField();
        txtPhone.setBounds(130, 100, 230, 25);
        contentPane.add(txtPhone);


        rbMale = new JRadioButton("Male", true);
        rbMale.setBounds(130, 140, 100, 25);
        rbFemale = new JRadioButton("Female");
        rbFemale.setBounds(235, 140, 120, 25);
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbMale);
        bg.add(rbFemale);
        contentPane.add(rbMale);
        contentPane.add(rbFemale);

        cbCitizenship = new JComboBox<>();
        cbCitizenship.setBounds(130, 180, 230, 25);
        contentPane.add(cbCitizenship);

        List<String> daftar = new ArrayList<>();
        for (String kode : Locale.getISOCountries())
            daftar.add(new Locale("", kode).getDisplayCountry(new Locale("id")));
        Collections.sort(daftar);
        daftar.forEach(cbCitizenship::addItem);
        cbCitizenship.setSelectedItem("Indonesia");

        JButton btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(130, 225, 100, 25);
        contentPane.add(btnSubmit);

        btnSubmit.addActionListener(e -> {
            String gender = rbMale.isSelected() ? "Male" : "Female";
            String hasil = "Data anda adalah:\n"
            		+ "Fullname: " + txtFullname.getText() 
                    + "\nEmail: " + txtEmail.getText()
                    + "\nPhone: " + txtPhone.getText()
                    + "\nGender: " + gender
                    + "\nCitizenship: " + cbCitizenship.getSelectedItem();
            JOptionPane.showMessageDialog(this, hasil);
            
            new Latihan01().setVisible(true);
            dispose();
        });
    }
}