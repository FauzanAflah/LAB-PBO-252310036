package JavaSwing;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.Random;

public class Quiz2 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private int skorPlayer = 0;
	private int skorComputer = 0;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Quiz2 frame = new Quiz2();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Quiz2() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblNewLabel = new JLabel("SKOR", SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel.setBounds(175, 10, 84, 15);
		contentPane.add(lblNewLabel);

		JLabel lblNewLabel_2 = new JLabel("0 - 0", SwingConstants.CENTER);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_2.setBounds(160, 30, 114, 25);
		contentPane.add(lblNewLabel_2);

		JLabel lblNewLabel_1 = new JLabel("PLAYER");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 10));
		lblNewLabel_1.setBounds(10, 50, 44, 12);
		contentPane.add(lblNewLabel_1);

		JLabel lblNewLabel_1_1 = new JLabel("COMPUTER", SwingConstants.RIGHT);
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.BOLD, 10));
		lblNewLabel_1_1.setBounds(340, 50, 74, 12);
		contentPane.add(lblNewLabel_1_1);

		JLabel lblNewLabel_3 = new JLabel("-", SwingConstants.CENTER);
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblNewLabel_3.setBounds(330, 125, 84, 30);
		contentPane.add(lblNewLabel_3);

		JLabel lblNewLabel_4 = new JLabel("Pilih!", SwingConstants.CENTER);
		lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 12));
		lblNewLabel_4.setBounds(125, 125, 185, 30);
		contentPane.add(lblNewLabel_4);

		JButton btnNewButton = new JButton("BATU");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String[] pilihan = { "BATU", "GUNTING", "KERTAS" };
				Random rand = new Random();
				String comp = pilihan[rand.nextInt(3)];
				lblNewLabel_3.setText(comp);

				if (comp.equals("BATU")) {
					lblNewLabel_4.setText("SERI!");
				} else if (comp.equals("GUNTING")) {
					skorPlayer++;
					lblNewLabel_4.setText("PLAYER MENANG!");
				} else {
					skorComputer++;
					lblNewLabel_4.setText("COMPUTER MENANG!");
				}
				lblNewLabel_2.setText(skorPlayer + " - " + skorComputer);
			}
			
			
		});
		btnNewButton.setBounds(10, 72, 84, 20);
		contentPane.add(btnNewButton);

		JButton btnNewButton_1 = new JButton("GUNTING");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String[] pilihan = { "BATU", "GUNTING", "KERTAS" };
				Random rand = new Random();
				String comp = pilihan[rand.nextInt(3)];
				lblNewLabel_3.setText(comp);

				if (comp.equals("GUNTING")) {
					lblNewLabel_4.setText("SERI!");
				} else if (comp.equals("KERTAS")) {
					skorPlayer++;
					lblNewLabel_4.setText("PLAYER MENANG!");
				} else {
					skorComputer++;
					lblNewLabel_4.setText("COMPUTER MENANG!");
				}
				lblNewLabel_2.setText(skorPlayer + " - " + skorComputer);
			}
			
		});
		btnNewButton_1.setBounds(10, 130, 84, 20);
		contentPane.add(btnNewButton_1);

		
		
		JButton btnNewButton_2 = new JButton("KERTAS");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String[] pilihan = { "BATU", "GUNTING", "KERTAS" };
				Random rand = new Random();
				String comp = pilihan[rand.nextInt(3)];
				lblNewLabel_3.setText(comp);

				if (comp.equals("KERTAS")) {
					lblNewLabel_4.setText("SERI!");
				} else if (comp.equals("BATU")) {
					skorPlayer++;
					lblNewLabel_4.setText("PLAYER MENANG!");
				} else {
					skorComputer++;
					lblNewLabel_4.setText("COMPUTER MENANG!");
				}
				lblNewLabel_2.setText(skorPlayer + " - " + skorComputer);
			}
		});
		btnNewButton_2.setBounds(10, 186, 84, 20);
		contentPane.add(btnNewButton_2);
		
	}
}
