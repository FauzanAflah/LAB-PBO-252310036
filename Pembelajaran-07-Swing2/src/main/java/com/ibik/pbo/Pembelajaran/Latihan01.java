package com.ibik.pbo.Pembelajaran;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import java.awt.CardLayout;
import javax.swing.JTextField;

public class Latihan01 extends JFrame {

	private static final long serialVersionUID = 1L;
	private final JLabel lblInfo = new JLabel("");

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
		setFont(new Font("Dialog", Font.ITALIC, 12));
		setTitle("Latihan01");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 476, 280);
		getContentPane().setLayout(null);
		
		JButton btnJapan = new JButton("ハロ―");
		btnJapan.setBounds(110, 40, 84, 20);
		getContentPane().add(btnJapan);
		
		JButton btnThai = new JButton("ทุกคน");
		btnThai.setBounds(257, 40, 84, 20);
		getContentPane().add(btnThai);
		
		JButton btnIBIK = new JButton("IBIK");
		btnIBIK.setBounds(183, 87, 84, 20);
		getContentPane().add(btnIBIK);
		
		btnJapan.addActionListener(e -> JOptionPane.showMessageDialog(
			    this,
			    "ハロ― is a word for 'Hello'",
			    "You just click ハロ―",
			    JOptionPane.INFORMATION_MESSAGE));
		
		btnThai.addActionListener(e -> JOptionPane.showMessageDialog(
			    this,
			    "ทุกคน is a word for 'Everyone'",
			    "You just click ทุกคน",
			    JOptionPane.INFORMATION_MESSAGE));
		
		btnIBIK.addActionListener(e -> JOptionPane.showMessageDialog(
			    this,
			    "IBIK is an acronym for 'Institut Bisnis dan Infotmatika Kesatuan",
			    "You just click IBIK",
			    JOptionPane.INFORMATION_MESSAGE));


	}
}
