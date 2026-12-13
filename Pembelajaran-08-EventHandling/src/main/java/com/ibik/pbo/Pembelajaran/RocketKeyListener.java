package com.ibik.pbo.Pembelajaran;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class RocketKeyListener extends JFrame implements KeyListener {

	private static final long serialVersionUID = 1L;
	private PanelGambar panel;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					RocketKeyListener frame = new RocketKeyListener();
					frame.setVisible(true);
					frame.panel.requestFocusInWindow();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public RocketKeyListener() {
		setTitle("Contoh Key Listener");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 600, 350);

		panel = new PanelGambar();
		panel.setBackground(Color.BLUE);
		panel.setFocusable(true);
		panel.addKeyListener(this);
		setContentPane(panel);
	}

	@Override
	public void keyPressed(KeyEvent e) {
		int kode = e.getKeyCode();

		if (kode == KeyEvent.VK_A || kode == KeyEvent.VK_LEFT) {
			panel.x = panel.x - 10;
		} else if (kode == KeyEvent.VK_D || kode == KeyEvent.VK_RIGHT) {
			panel.x = panel.x + 10;
		} else if (kode == KeyEvent.VK_W || kode == KeyEvent.VK_UP) {
			panel.y = panel.y - 10;
		} else if (kode == KeyEvent.VK_S || kode == KeyEvent.VK_DOWN) {
			panel.y = panel.y + 10;
		}

		panel.cekUjung();
		panel.repaint();
	}

	@Override
	public void keyReleased(KeyEvent e) {
	}

	@Override
	public void keyTyped(KeyEvent e) {
	}

	class PanelGambar extends JPanel {

		private static final long serialVersionUID = 1L;
		int x = 250;
		int y = 150;
		int lebar = 120;
		int tinggi = 68;
		Image roketKanan;
		Image roketKiri;
		Image roket;

		PanelGambar() {
			java.io.File f = new java.io.File("roket_kanan.png");
			System.out.println("Dicari di: " + f.getAbsolutePath());
			System.out.println("Ada? " + f.exists());
			
			
			roketKanan = new ImageIcon("roket_kanan.png")
					.getImage().getScaledInstance(lebar, tinggi, Image.SCALE_SMOOTH);
			roketKiri = new ImageIcon("roket_kiri.png")
					.getImage().getScaledInstance(lebar, tinggi, Image.SCALE_SMOOTH);
			roket = roketKanan;
		}

		void cekUjung() {
			boolean diUjung = false;

			if (x <= 0) {
				x = 0;
				diUjung = true;
			}
			if (x >= getWidth() - lebar) {
				x = getWidth() - lebar;
				diUjung = true;
			}
			if (y <= 0) {
				y = 0;
				diUjung = true;
			}
			if (y >= getHeight() - tinggi) {
				y = getHeight() - tinggi;
				diUjung = true;
			}

			if (diUjung) {
				if (roket == roketKanan) {
					roket = roketKiri;
				} else {
					roket = roketKanan;
				}
			}
		}

		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			g.drawImage(roket, x, y, this);
		}
	}
}