package appcalculo.gui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;

import appcalculo.domain.Person;
import appcalculo.domain.Process;

public class WindowOperation extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	
	private JPanel contentPane;	
	private JTextField txtNote1, txtNote2, txtNote3, txtName;
	private JButton btnCalculate, btnPrintTotal;
	private JLabel lblName, lblAverage, lblResAverage, lblResult;
	
	Process myProcess;
	private JButton btnConsult;
	private JLabel lblDocument;
	private JTextField txtDocument;
	
	public WindowOperation() {
		myProcess = new Process();
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(491, 382);
		setTitle("Calculo de Promedio");
		setLocationRelativeTo(null);
		setResizable(false);
		initializeComponents();
	}
	
	private void initializeComponents() {
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblTitle = new JLabel("CALCULAR PROMEDIO");
		lblTitle.setBackground(Color.black);
		lblTitle.setForeground(Color.white);
		lblTitle.setOpaque(true);
		lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitle.setFont(new Font("Tahoma", Font.PLAIN, 25));
		lblTitle.setBounds(0, 0, 477, 50);
		contentPane.add(lblTitle);
		
		txtDocument = new JTextField();
		txtDocument.setColumns(10);
		txtDocument.setBounds(318, 62, 159, 21);
		contentPane.add(txtDocument);
		
		lblName = new JLabel("Nombre");
		lblName.setBounds(10, 64, 60, 17);
		contentPane.add(lblName);
		
		txtName = new JTextField();
		txtName.setColumns(10);
		txtName.setBounds(70, 62, 159, 21);
		contentPane.add(txtName);
		
		JLabel lblNote1 = new JLabel("Nota1");
		lblNote1.setBounds(12, 104, 60, 17);
		contentPane.add(lblNote1);
		
		txtNote1 = new JTextField();
		txtNote1.setColumns(10);
		txtNote1.setBounds(84, 102, 48, 21);
		contentPane.add(txtNote1);
		
		JLabel lblNote2 = new JLabel("Nota2");
		lblNote2.setBounds(142, 104, 60, 17);
		contentPane.add(lblNote2);
		
		txtNote2 = new JTextField();
		txtNote2.setColumns(10);
		txtNote2.setBounds(193, 102, 48, 21);
		contentPane.add(txtNote2);
		
		JLabel lblNote3 = new JLabel("Nota3");
		lblNote3.setBounds(259, 104, 60, 17);
		contentPane.add(lblNote3);
		
		txtNote3 = new JTextField();
		txtNote3.setColumns(10);
		txtNote3.setBounds(310, 102, 48, 21);
		contentPane.add(txtNote3);
		
		lblResult = new JLabel("Resultado");
		lblResult.setBounds(12, 227, 229, 17);
		contentPane.add(lblResult);
		
		lblResAverage = new JLabel("");
		lblResAverage.setBounds(84, 178, 157, 17);
		contentPane.add(lblResAverage);
		
		lblAverage = new JLabel("Promedio");
		lblAverage.setBounds(12, 178, 60, 17);
		contentPane.add(lblAverage);
		
		btnCalculate = new JButton("Calcular");
		btnCalculate.setBounds(253, 168, 105, 27);
		btnCalculate.addActionListener(this);
		contentPane.add(btnCalculate);
		
		btnPrintTotal = new JButton("Imprimir Total");
		btnPrintTotal.addActionListener(this);
		btnPrintTotal.setBounds(27, 299, 202, 27);
		contentPane.add(btnPrintTotal);
		
		btnConsult = new JButton("Consultar");
		btnConsult.setBounds(243, 299, 202, 27);
		btnConsult.addActionListener(this);
		contentPane.add(btnConsult);
		
		lblDocument = new JLabel("Documento");
		lblDocument.setBounds(243, 64, 76, 17);
		contentPane.add(lblDocument);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCalculate) {
			calculateAverage();
		}
		else if (e.getSource() == btnPrintTotal) {
			myProcess.printStudentList();
		}
		else if (e.getSource() == btnConsult) {
			WindowConsult myWindowConsutl = new WindowConsult();
			myWindowConsutl.assignProcess(myProcess);
			myWindowConsutl.setVisible(true);
		}

	}

	private void calculateAverage() {
		
		Person student = new Person();
		
		student.setName(txtName.getText());
		student.setDocument(txtDocument.getText());
		
		try {
			student.setNote1(Double.parseDouble(txtNote1.getText()));
			student.setNote2(Double.parseDouble(txtNote2.getText()));
			student.setNote3(Double.parseDouble(txtNote3.getText()));
			//double promedio = myProcess.calculateAverage(student);
			student.setAverage(myProcess.calculateAverage(student));
			
			lblResAverage.setText(student.getAverage() + "");
			
			String result = myProcess.calculateFinal(student.getAverage());
			
			myProcess.registerBD(student);
			
			if(result.equals("APROBADO")) {
				lblResult.setText("PASO LA MATERIA");
				lblResult.setForeground(Color.GREEN);
			} else {
				lblResult.setText("PERDIO LA MATERIA");
				lblResult.setForeground(Color.RED);
			}
			
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(null, "Error ingreso de texto", "ERROR", JOptionPane.ERROR_MESSAGE);
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null, "Ocurre un error, verifique los datos", "ERROR", JOptionPane.ERROR_MESSAGE);
			System.out.println("ESTE ES EL ERROR ==> " + e.getMessage());
			e.printStackTrace();
		}
		
		
		
	}
}
