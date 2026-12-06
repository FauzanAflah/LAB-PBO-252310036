package Praktikum9;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JLabel;
import javax.swing.BoxLayout;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public class DataMahasiswaUI extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField namaField;
	private JTextField npmField;
	private JTextField kelasField;
	private JTable table;
	private DefaultTableModel model;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DataMahasiswaUI frame = new DataMahasiswaUI();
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
	public DataMahasiswaUI() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 700, 300);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnNewMenu = new JMenu("New menu");
		menuBar.add(mnNewMenu);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("New menu item");
		mnNewMenu.add(mntmNewMenuItem);
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("New menu item");
		mnNewMenu.add(mntmNewMenuItem_1);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		contentPane.add(panel, BorderLayout.WEST);
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		
		JLabel lblNewLabel = new JLabel("Nama");
		panel.add(lblNewLabel);
		
		namaField = new JTextField();
		namaField.setMaximumSize(new Dimension(240, 20));
		panel.add(namaField);
		namaField.setColumns(10);
		
		JLabel lblKelas = new JLabel("NPM");
		panel.add(lblKelas);
		
		npmField = new JTextField();
		npmField.setMaximumSize(new Dimension(240, 20));
		npmField.setColumns(10);
		panel.add(npmField);
		
		JLabel lblKelas_1 = new JLabel("Kelas");
		panel.add(lblKelas_1);
		
		kelasField = new JTextField();
		kelasField.setMaximumSize(new Dimension(240, 20));
		kelasField.setColumns(10);
		panel.add(kelasField);
		
		JButton add = new JButton("Add");
		panel.add(add);
		
		JButton delete = new JButton("Delete");
		panel.add(delete);
		
		JButton reset = new JButton("Reset");
		panel.add(reset);
		
		JScrollPane scrollPane = new JScrollPane();
		contentPane.add(scrollPane, BorderLayout.CENTER);
		
		String[] header = {
				"Nama",
				"NPM",
				"Kelas"
		};
		
		model = new DefaultTableModel(header, 0);
		
		table = new JTable(model);
		scrollPane.setViewportView(table);

	}

}
