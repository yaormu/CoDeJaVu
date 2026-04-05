package appcalculo.gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import appcalculo.domain.Person;
import appcalculo.domain.Process;

import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JButton;

public class WindowInformation extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtName, txtDocument, txtNote1, txtNote2, txtNote3;
	private JButton btnConsultData, btnPrintTotal;
	private Process myProcess;
	
	public WindowInformation() {
		//setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		
		contentPane = new JPanel();
		contentPane.setLayout(null);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPane, BorderLayout.CENTER);
		
		JLabel lblConsulta = new JLabel("CONSULTA");
		lblConsulta.setOpaque(true);
		lblConsulta.setHorizontalAlignment(SwingConstants.CENTER);
		lblConsulta.setForeground(Color.WHITE);
		lblConsulta.setFont(new Font("Dialog", Font.PLAIN, 25));
		lblConsulta.setBackground(Color.BLACK);
		lblConsulta.setBounds(0, 0, 445, 50);
		contentPane.add(lblConsulta);
		
		JLabel lblName = new JLabel("Nombre");
		lblName.setBounds(10, 97, 60, 17);
		contentPane.add(lblName);
		
		txtName = new JTextField();
		txtName.setEditable(false);
		txtName.setColumns(10);
		txtName.setBounds(82, 95, 159, 21);
		contentPane.add(txtName);
		
		JLabel lblDocument = new JLabel("Documento");
		lblDocument.setBounds(231, 53, 79, 17);
		contentPane.add(lblDocument);
		
		txtDocument = new JTextField();
		txtDocument.setColumns(10);
		txtDocument.setBounds(328, 51, 106, 21);
		contentPane.add(txtDocument);
		
		JLabel lblNote2 = new JLabel("Nota2");
		lblNote2.setBounds(142, 137, 60, 17);
		contentPane.add(lblNote2);
		
		txtNote2 = new JTextField();
		txtNote2.setEditable(false);
		txtNote2.setColumns(10);
		txtNote2.setBounds(193, 135, 48, 21);
		contentPane.add(txtNote2);
		
		JLabel lblNote3 = new JLabel("Nota3");
		lblNote3.setBounds(259, 137, 60, 17);
		contentPane.add(lblNote3);
		
		txtNote3 = new JTextField();
		txtNote3.setEditable(false);
		txtNote3.setColumns(10);
		txtNote3.setBounds(310, 135, 48, 21);
		contentPane.add(txtNote3);
		
		JLabel lblResult = new JLabel("Resultado");
		lblResult.setBounds(12, 227, 229, 17);
		contentPane.add(lblResult);
		
		JLabel lblResAverage = new JLabel("");
		lblResAverage.setBounds(84, 178, 157, 17);
		contentPane.add(lblResAverage);
		
		JLabel lblAverage = new JLabel("Promedio");
		lblAverage.setBounds(12, 178, 60, 17);
		contentPane.add(lblAverage);
		
		btnConsultData = new JButton("Consultar Datos");
		btnConsultData.setBounds(253, 168, 140, 27);
		btnConsultData.addActionListener(this);
		contentPane.add(btnConsultData);
		
		btnPrintTotal = new JButton("Imprimir Total");
		btnPrintTotal.setBounds(27, 299, 202, 27);
		contentPane.add(btnPrintTotal);
		
		
		JLabel lblNote1 = new JLabel("Nota 1");
		lblNote1.setBounds(12, 135, 60, 17);
		contentPane.add(lblNote1);
		
		txtNote1 = new JTextField();
		txtNote1.setEditable(false);
		txtNote1.setColumns(10);
		txtNote1.setBounds(63, 133, 48, 21);
		contentPane.add(txtNote1);
	}
	
	public WindowInformation(Process myProcess) {
		this.myProcess = myProcess;
	}

	public void inicilizateComponent() {
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
	}
	

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnConsultData) {
			Person myStudent = myProcess.getStudent(txtDocument.getText());
			
			if (myStudent != null) {
				txtName.setText(myStudent.getName());
				txtNote1.setText(myStudent.getNote1() + "");
				txtNote2.setText(myStudent.getNote2() + "");
				txtNote3.setText(myStudent.getNote3() + "");
			} else {
				JOptionPane.showMessageDialog(null, "No existe estudiante por ese código");
			}
		}
		
	}

	public void assignProcess(Process myProcess) {
		this.myProcess = myProcess;
		
	}

	
}
