package com.ibik.pbo.Pembelajaran;

import java.awt.EventQueue;
import java.awt.Font;
import java.util.Enumeration;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

public class Form extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textNpm;
	private JTextField textNama;
	private JTable table;
	private DefaultTableModel model;
	private ButtonGroup bgNilai;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				new Form().setVisible(true);
			}
		});
	}

	public Form() {
		setTitle("Form");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 600, 360);

		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		JMenu mnFile = new JMenu("File");
		menuBar.add(mnFile);
		JMenuItem miNew = new JMenuItem("New");
		JMenuItem miSave = new JMenuItem("Save");
		JMenuItem miExit = new JMenuItem("Exit");
		mnFile.add(miNew);
		mnFile.add(miSave);
		mnFile.add(miExit);

		JMenu mnEdit = new JMenu("Edit");
		menuBar.add(mnEdit);
		JMenu mnHelp = new JMenu("Help");
		menuBar.add(mnHelp);

		contentPane = new JPanel();
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblTitle = new JLabel("FORM PENILAIAN MATAKULIAH PBO", SwingConstants.CENTER);
		lblTitle.setFont(new Font("SansSerif", Font.PLAIN, 18));
		lblTitle.setBounds(10, 8, 570, 24);
		contentPane.add(lblTitle);

		JPanel panelData = new JPanel();
		panelData.setBorder(new TitledBorder("Data Mahasiswa"));
		panelData.setBounds(10, 40, 240, 262);
		panelData.setLayout(null);
		contentPane.add(panelData);

		JLabel lblNpm = new JLabel("NPM");
		lblNpm.setBounds(10, 25, 60, 16);
		panelData.add(lblNpm);

		textNpm = new JTextField();
		textNpm.setBounds(10, 45, 220, 28);
		panelData.add(textNpm);

		JLabel lblNama = new JLabel("Nama");
		lblNama.setBounds(10, 85, 60, 16);
		panelData.add(lblNama);

		textNama = new JTextField();
		textNama.setBounds(10, 105, 220, 28);
		panelData.add(textNama);

		JLabel lblNilai = new JLabel("Nilai");
		lblNilai.setBounds(10, 145, 60, 16);
		panelData.add(lblNilai);

		JRadioButton rbA = new JRadioButton("A");
		rbA.setBounds(10, 168, 38, 20);
		panelData.add(rbA);

		JRadioButton rbB = new JRadioButton("B");
		rbB.setBounds(50, 168, 38, 20);
		panelData.add(rbB);

		JRadioButton rbC = new JRadioButton("C");
		rbC.setBounds(90, 168, 38, 20);
		panelData.add(rbC);

		JRadioButton rbD = new JRadioButton("D");
		rbD.setBounds(130, 168, 38, 20);
		panelData.add(rbD);

		JRadioButton rbE = new JRadioButton("E");
		rbE.setBounds(170, 168, 38, 20);
		panelData.add(rbE);

		JRadioButton rbF = new JRadioButton("F");
		rbF.setBounds(205, 168, 35, 20);
		panelData.add(rbF);

		
		bgNilai = new ButtonGroup();
		bgNilai.add(rbA);
		bgNilai.add(rbB);
		bgNilai.add(rbC);
		bgNilai.add(rbD);
		bgNilai.add(rbE);
		bgNilai.add(rbF);

		JButton btnSave = new JButton("Save");
		btnSave.setBounds(10, 210, 70, 30);
		panelData.add(btnSave);

		JButton btnDelete = new JButton("Delete");
		btnDelete.setBounds(85, 210, 70, 30);
		panelData.add(btnDelete);

		JButton btnClear = new JButton("Clear");
		btnClear.setBounds(160, 210, 70, 30);
		panelData.add(btnClear);

		model = new DefaultTableModel(new String[] { "NPM", "Nama", "Nilai" }, 0);
		model.addRow(new Object[] { "252310036", "M Fauzan Aflah", "B" });
		
		table = new JTable(model);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(260, 40, 320, 262);
		contentPane.add(scrollPane);

		btnSave.addActionListener(e -> simpan());
		miSave.addActionListener(e -> simpan());

		btnClear.addActionListener(e -> bersihkan());
		miNew.addActionListener(e -> bersihkan());

		btnDelete.addActionListener(e -> {
			int baris = table.getSelectedRow();
			if (baris >= 0) {
				model.removeRow(baris);
			} else {
				JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus");
			}
		});
		

		miExit.addActionListener(e -> System.exit(0));
	}

	
	private String getNilai() {
		Enumeration<AbstractButton> semua = bgNilai.getElements();
		while (semua.hasMoreElements()) {
			AbstractButton rb = semua.nextElement();
			if (rb.isSelected()) {
				return rb.getText();
			}
		}
		return null;
	}

	
	
	private void simpan() {
		String nilai = getNilai();
		if (textNpm.getText().isEmpty() || textNama.getText().isEmpty() || nilai == null) {
			JOptionPane.showMessageDialog(this, "NPM, Nama, dan Nilai harus diisi");
			return;
		}
		model.addRow(new Object[] { textNpm.getText(), textNama.getText(), nilai });
		bersihkan();
	}

	private void bersihkan() {
		textNpm.setText("");
		textNama.setText("");
		bgNilai.clearSelection();
	}
}