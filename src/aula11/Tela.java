package aula11;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JRadioButton;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;

public class Tela extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tela frame = new Tela();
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
	public Tela() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 543, 446);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 240));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblTitulo = new JLabel("Faça seu Pedido: ");
		lblTitulo.setForeground(new Color(139, 0, 0));
		lblTitulo.setFont(new Font("Segoe UI Black", Font.PLAIN, 20));
		lblTitulo.setBounds(106, 30, 220, 41);
		contentPane.add(lblTitulo);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\icons8-comida-rápida-64.png"));
		lblNewLabel.setBounds(22, 11, 74, 64);
		contentPane.add(lblNewLabel);
		
		JPanel panel = new JPanel();
		panel.setBorder(new LineBorder(new Color(0, 0, 0), 0, true));
		panel.setBackground(new Color(255, 255, 255));
		panel.setBounds(22, 86, 472, 312);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblLanche = new JLabel("Escolha seu lanche");
		lblLanche.setForeground(new Color(99, 78, 75));
		lblLanche.setBounds(68, 11, 171, 24);
		panel.add(lblLanche);
		lblLanche.setFont(new Font("Yu Gothic", Font.BOLD, 14));
		
		JComboBox cmBoxLanche = new JComboBox();
		cmBoxLanche.setBounds(68, 33, 143, 22);
		panel.add(cmBoxLanche);
		cmBoxLanche.setBackground(new Color(255, 255, 240));
		cmBoxLanche.setFont(new Font("Tahoma", Font.PLAIN, 14));
		cmBoxLanche.setModel(new DefaultComboBoxModel(new String[] {"", "X-Burguer", "X-Salada", "X-Bacon"}));
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setBackground(new Color(192, 192, 192));
		lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\icons8-hambúrguer-bubbles\\icons8-hambúrguer-50.png"));
		lblNewLabel_1.setBounds(10, 11, 48, 50);
		panel.add(lblNewLabel_1);
		
		JLabel lblEscolhaOTamanho = new JLabel("Escolha o tamanho");
		lblEscolhaOTamanho.setForeground(new Color(99, 78, 75));
		lblEscolhaOTamanho.setFont(new Font("Yu Gothic", Font.BOLD, 14));
		lblEscolhaOTamanho.setBounds(68, 72, 171, 24);
		panel.add(lblEscolhaOTamanho);
		
		JRadioButton rdGrande = new JRadioButton("Grande");
		rdGrande.setBackground(new Color(255, 255, 255));
		rdGrande.setBounds(68, 90, 81, 22);
		panel.add(rdGrande);
		
		JRadioButton rdMedia = new JRadioButton("Média");
		rdMedia.setBackground(new Color(255, 255, 255));
		rdMedia.setBounds(158, 90, 81, 22);
		panel.add(rdMedia);
		
		JRadioButton rdPequena = new JRadioButton("Pequena");
		rdPequena.setBackground(new Color(255, 255, 255));
		rdPequena.setBounds(245, 90, 81, 22);
		panel.add(rdPequena);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\icons8-batatas-fritas-kawaii-bubbles\\icons8-batatas-fritas-kawaii-50.png"));
		lblNewLabel_2.setBounds(10, 72, 48, 43);
		panel.add(lblNewLabel_2);
		
		JLabel lblEscolhaABebida = new JLabel("Escolha a bebida");
		lblEscolhaABebida.setForeground(new Color(99, 78, 75));
		lblEscolhaABebida.setFont(new Font("Yu Gothic", Font.BOLD, 14));
		lblEscolhaABebida.setBounds(68, 137, 171, 24);
		panel.add(lblEscolhaABebida);
		
		JComboBox cmBoxBebida = new JComboBox();
		cmBoxBebida.setBackground(new Color(255, 255, 255));
		cmBoxBebida.setModel(new DefaultComboBoxModel(new String[] {"", "Coca Cola", "Fanta ", "Guaraná"}));
		cmBoxBebida.setBounds(68, 162, 143, 22);
		panel.add(cmBoxBebida);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\icons8-soda-kawaii-bubbles\\icons8-soda-kawaii-50.png"));
		lblNewLabel_3.setBounds(10, 137, 48, 39);
		panel.add(lblNewLabel_3);
		
		JLabel lblAdicionais = new JLabel("Adicionais");
		lblAdicionais.setForeground(new Color(99, 78, 75));
		lblAdicionais.setFont(new Font("Yu Gothic", Font.BOLD, 14));
		lblAdicionais.setBounds(62, 202, 171, 24);
		panel.add(lblAdicionais);
		
		JCheckBox chckBacon = new JCheckBox("Bacon");
		chckBacon.setBackground(new Color(255, 255, 255));
		chckBacon.setBounds(62, 221, 98, 22);
		panel.add(chckBacon);
		
		JCheckBox chckCheddar = new JCheckBox("Cheddar");
		chckCheddar.setBackground(new Color(255, 255, 255));
		chckCheddar.setBounds(62, 246, 98, 22);
		panel.add(chckCheddar);
		
		JCheckBox chckPicles = new JCheckBox("Picles");
		chckPicles.setBounds(62, 271, 98, 22);
		chckPicles.setBackground(new Color(255, 255, 255));
		panel.add(chckPicles);
		
		JButton btnPedir = new JButton("Pedir");
		btnPedir.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\icons8-selecionado-16.png"));
		btnPedir.setBackground(new Color(128, 0, 0));
		btnPedir.setForeground(new Color(255, 255, 255));
		btnPedir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnPedir.setBounds(364, 271, 98, 26);
		panel.add(btnPedir);

	}
}
