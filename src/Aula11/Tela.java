package Aula11;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.Font;
import javax.swing.ImageIcon;
import java.awt.Toolkit;
import javax.swing.JRadioButton;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import javax.swing.JTextField;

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
		setTitle("Lanchonete");
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\visit0051\\Pictures\\burguer2.png"));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 425);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblPedido = new JLabel("Faça Seu Pedido:");
		lblPedido.setForeground(new Color(255, 0, 0));
		lblPedido.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
		lblPedido.setBounds(143, 11, 188, 34);
		contentPane.add(lblPedido);
		
		JLabel lblLancheicon = new JLabel("");
		lblLancheicon.setIcon(new ImageIcon("C:\\Users\\visit0051\\Pictures\\icons8-hambúrguer-32.png"));
		lblLancheicon.setBounds(12, 56, 36, 34);
		contentPane.add(lblLancheicon);
		
		JComboBox cmBoxLanche = new JComboBox();
		cmBoxLanche.setForeground(new Color(255, 0, 0));
		cmBoxLanche.setFont(new Font("Comic Sans MS", Font.PLAIN, 15));
		cmBoxLanche.setModel(new DefaultComboBoxModel(new String[] {"", "X-Burguer", "X-Salada", "X-Bacon", "X-Tudo"}));
		cmBoxLanche.setBounds(58, 91, 188, 22);
		contentPane.add(cmBoxLanche);
		
		JLabel lblIcon = new JLabel("");
		lblIcon.setIcon(new ImageIcon("C:\\Users\\visit0051\\Pictures\\burger.png"));
		lblIcon.setBounds(112, 11, 36, 34);
		contentPane.add(lblIcon);
		
		JLabel lblLanche = new JLabel("Escolha seu lanche:");
		lblLanche.setFont(new Font("Comic Sans MS", Font.PLAIN, 20));
		lblLanche.setBounds(58, 56, 192, 28);
		contentPane.add(lblLanche);
		
		JLabel lblBatataicon = new JLabel("New label");
		lblBatataicon.setIcon(new ImageIcon("C:\\Users\\visit0051\\Pictures\\icons8-batata-frita-32.png"));
		lblBatataicon.setBounds(12, 121, 36, 40);
		contentPane.add(lblBatataicon);
		
		JLabel lblTamanho = new JLabel("Escolha o tamanho:");
		lblTamanho.setFont(new Font("Comic Sans MS", Font.PLAIN, 20));
		lblTamanho.setBounds(58, 124, 188, 27);
		contentPane.add(lblTamanho);
		
		JRadioButton rdGrande = new JRadioButton("Grande");
		rdGrande.setFont(new Font("Comic Sans MS", Font.PLAIN, 12));
		rdGrande.setBounds(58, 158, 72, 23);
		contentPane.add(rdGrande);
		
		JRadioButton rbMedio = new JRadioButton("Médio");
		rbMedio.setFont(new Font("Comic Sans MS", Font.PLAIN, 12));
		rbMedio.setBounds(131, 158, 61, 23);
		contentPane.add(rbMedio);
		
		JRadioButton rbPequeno = new JRadioButton("Pequeno");
		rbPequeno.setFont(new Font("Comic Sans MS", Font.PLAIN, 12));
		rbPequeno.setBounds(194, 158, 67, 23);
		contentPane.add(rbPequeno);
		
		JLabel lblBebida = new JLabel("Escolha a Bebida:");
		lblBebida.setFont(new Font("Comic Sans MS", Font.PLAIN, 20));
		lblBebida.setBounds(58, 196, 192, 21);
		contentPane.add(lblBebida);
		
		JComboBox cmBoxBebida = new JComboBox();
		cmBoxBebida.setModel(new DefaultComboBoxModel(new String[] {"", "Coca Cola", "Fanta", "Guaraná", "Pepsi"}));
		cmBoxBebida.setForeground(Color.RED);
		cmBoxBebida.setFont(new Font("Comic Sans MS", Font.PLAIN, 15));
		cmBoxBebida.setBounds(58, 228, 173, 22);
		contentPane.add(cmBoxBebida);
		
		JLabel lblBebidaicon = new JLabel("");
		lblBebidaicon.setIcon(new ImageIcon("C:\\Users\\visit0051\\Pictures\\icons8-refrigerante-32.png"));
		lblBebidaicon.setBounds(12, 217, 36, 33);
		contentPane.add(lblBebidaicon);
		
		JLabel lblAdicionais = new JLabel("Adicionais:");
		lblAdicionais.setFont(new Font("Comic Sans MS", Font.PLAIN, 20));
		lblAdicionais.setBounds(58, 261, 112, 24);
		contentPane.add(lblAdicionais);
		
		JCheckBox chckBacon = new JCheckBox("Bacon");
		chckBacon.setFont(new Font("Comic Sans MS", Font.PLAIN, 12));
		chckBacon.setBounds(58, 292, 97, 23);
		contentPane.add(chckBacon);
		
		JCheckBox chckCheddar = new JCheckBox("Cheddar");
		chckCheddar.setFont(new Font("Comic Sans MS", Font.PLAIN, 12));
		chckCheddar.setBounds(58, 318, 97, 23);
		contentPane.add(chckCheddar);
		
		JCheckBox chckPicles = new JCheckBox("Picles");
		chckPicles.setFont(new Font("Comic Sans MS", Font.PLAIN, 12));
		chckPicles.setBounds(58, 344, 97, 23);
		contentPane.add(chckPicles);
		
		JButton btnPedir = new JButton("Pedir");
		btnPedir.setFont(new Font("Comic Sans MS", Font.PLAIN, 12));
		btnPedir.setIcon(new ImageIcon("C:\\Users\\visit0051\\Pictures\\icons8-certo-30.png"));
		btnPedir.setBounds(321, 344, 103, 23);
		contentPane.add(btnPedir);

	}
}
