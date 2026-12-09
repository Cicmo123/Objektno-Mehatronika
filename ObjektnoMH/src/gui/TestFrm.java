package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;

public class TestFrm extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TestFrm frame = new TestFrm();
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
	public TestFrm() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 895, 547);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panelnorth = new JPanel();
		contentPane.add(panelnorth, BorderLayout.NORTH);
		
		JLabel lblNewLabel = new JLabel("Aplikacija za promenu boja");
		lblNewLabel.setFont(new Font("Times New Roman", Font.PLAIN, 31));
		panelnorth.add(lblNewLabel);
		
		JPanel panelcenter = new JPanel();
		contentPane.add(panelcenter, BorderLayout.CENTER);
		GridBagLayout gbl_panelcenter = new GridBagLayout();
		gbl_panelcenter.columnWidths = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 15, 15, 15, 0, 0, 0};
		gbl_panelcenter.rowHeights = new int[]{0, 0, 15, 0, 15, 0, 15, 0, 0, 0};
		gbl_panelcenter.columnWeights = new double[]{1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE};
		gbl_panelcenter.rowWeights = new double[]{1.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, Double.MIN_VALUE};
		panelcenter.setLayout(gbl_panelcenter);
		
		JLabel lblNewLabel_1 = new JLabel("Crvena");
		GridBagConstraints gbc_lblNewLabel_1 = new GridBagConstraints();
		gbc_lblNewLabel_1.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel_1.gridx = 8;
		gbc_lblNewLabel_1.gridy = 1;
		panelcenter.add(lblNewLabel_1, gbc_lblNewLabel_1);
		
		JButton btnRed = new JButton("\tCrvena\r\n");
		GridBagConstraints gbc_btnRed = new GridBagConstraints();
		gbc_btnRed.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnRed.insets = new Insets(0, 0, 5, 5);
		gbc_btnRed.gridx = 12;
		gbc_btnRed.gridy = 1;
		panelcenter.add(btnRed, gbc_btnRed);
		
		JLabel lblNewLabel_2 = new JLabel("Plava\r\n");
		GridBagConstraints gbc_lblNewLabel_2 = new GridBagConstraints();
		gbc_lblNewLabel_2.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel_2.gridx = 8;
		gbc_lblNewLabel_2.gridy = 3;
		panelcenter.add(lblNewLabel_2, gbc_lblNewLabel_2);
		
		JButton btnBlue = new JButton("Plava\r\n");
		GridBagConstraints gbc_btnBlue = new GridBagConstraints();
		gbc_btnBlue.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnBlue.insets = new Insets(0, 0, 5, 5);
		gbc_btnBlue.gridx = 12;
		gbc_btnBlue.gridy = 3;
		panelcenter.add(btnBlue, gbc_btnBlue);
		
		JLabel lblNewLabel_3 = new JLabel("Zuta");
		GridBagConstraints gbc_lblNewLabel_3 = new GridBagConstraints();
		gbc_lblNewLabel_3.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel_3.gridx = 8;
		gbc_lblNewLabel_3.gridy = 5;
		panelcenter.add(lblNewLabel_3, gbc_lblNewLabel_3);
		
		JButton btnYellow = new JButton("Zuta\r\n");
		GridBagConstraints gbc_btnYellow = new GridBagConstraints();
		gbc_btnYellow.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnYellow.insets = new Insets(0, 0, 5, 5);
		gbc_btnYellow.gridx = 12;
		gbc_btnYellow.gridy = 5;
		panelcenter.add(btnYellow, gbc_btnYellow);
		
		JLabel lblNewLabel_4 = new JLabel("Nasumicna");
		GridBagConstraints gbc_lblNewLabel_4 = new GridBagConstraints();
		gbc_lblNewLabel_4.insets = new Insets(0, 0, 5, 5);
		gbc_lblNewLabel_4.gridx = 8;
		gbc_lblNewLabel_4.gridy = 7;
		panelcenter.add(lblNewLabel_4, gbc_lblNewLabel_4);
		
		JButton btnRandom = new JButton("Nasumicna");
		GridBagConstraints gbc_btnRandom = new GridBagConstraints();
		gbc_btnRandom.fill = GridBagConstraints.HORIZONTAL;
		gbc_btnRandom.insets = new Insets(0, 0, 5, 5);
		gbc_btnRandom.gridx = 12;
		gbc_btnRandom.gridy = 7;
		panelcenter.add(btnRandom, gbc_btnRandom);
		
		JPanel panelsouth = new JPanel();
		contentPane.add(panelsouth, BorderLayout.SOUTH);
		
		JButton btnNewButton = new JButton("Klikni me\r\n");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(null, "Prvi korak ka izradi grafickog interfejsa");
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 31));
		panelsouth.add(btnNewButton);

	}

}
