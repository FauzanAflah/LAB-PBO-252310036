package com.ibik.pbo.Pembelajaran;

import java.awt.EventQueue;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;



public class TicTacToe extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblScore;
	private JButton[] btn = new JButton[9];
	private String pemain = "X";
	private int skorX = 0;
	private int skorO = 0;
	private int jumlahIsi = 0;

	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TicTacToe frame = new TicTacToe();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public TicTacToe() {
		setTitle("Tic Tac Toe");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 300, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);

		lblScore = new JLabel("Score X:0 O:0");
		lblScore.setHorizontalAlignment(SwingConstants.CENTER);
		contentPane.add(lblScore, BorderLayout.NORTH);

		JPanel panelKotak = new JPanel();
		panelKotak.setLayout(new GridLayout(3, 3, 5, 5));
		contentPane.add(panelKotak, BorderLayout.CENTER);

		for (int i = 0; i < 9; i++) {
			btn[i] = new JButton("");
			btn[i].setBackground(Color.WHITE);
			btn[i].setFont(new Font("Tahoma", Font.BOLD, 28));
			btn[i].addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					JButton b = (JButton) e.getSource();
					isiKotak(b);
				}
			});
			panelKotak.add(btn[i]);
		}
	}

	private void isiKotak(JButton b) {
		if (!b.getText().equals("")) {
			return;
		}
		b.setText(pemain);
		jumlahIsi++;

		if (cekMenang()) {
			int poin;
			if (pemain.equals("X")) {
				skorX++;
				poin = skorX;
			} else {
				skorO++;
				poin = skorO;
			}
			lblScore.setText("Score X:" + skorX + " O:" + skorO);
			JOptionPane.showMessageDialog(this, pemain + " got point " + poin);
			kosongkan();
		} else if (jumlahIsi == 9) {
			JOptionPane.showMessageDialog(this, "Permainan seri");
			kosongkan();
		} else {
			if (pemain.equals("X")) {
				pemain = "O";
			} else {
				pemain = "X";
			}
		}
	}

	private boolean cekMenang() {
		for (int i = 0; i < 9; i += 3) {
			if (sama(i, i + 1, i + 2)) {
				return true;
			}
		}
		for (int i = 0; i < 3; i++) {
			if (sama(i, i + 3, i + 6)) {
				return true;
			}
		}
		if (sama(0, 4, 8) || sama(2, 4, 6)) {
			return true;
		}
		return false;
	}

	private boolean sama(int a, int b, int c) {
		String x = btn[a].getText();
		return !x.equals("") && x.equals(btn[b].getText()) && x.equals(btn[c].getText());
	}

	private void kosongkan() {
		for (int i = 0; i < 9; i++) {
			btn[i].setText("");
		}
		jumlahIsi = 0;
		pemain = "X";
	}
}