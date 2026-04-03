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

public class WindowOperation extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	
	private JPanel contentPane;	
	private JTextField txtNote1, txtNote2, txtNote3;
	private JButton btnCalculate;
	private JLabel lblAverage, lblResAverage, lblResult;
	
	public WindowOperation() {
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
		
		JLabel lblNote1 = new JLabel("Nota1");
		lblNote1.setBounds(12, 63, 60, 17);
		contentPane.add(lblNote1);
		
		txtNote1 = new JTextField();
		txtNote1.setColumns(10);
		txtNote1.setBounds(84, 61, 48, 21);
		contentPane.add(txtNote1);
		
		JLabel lblNote2 = new JLabel("Nota2");
		lblNote2.setBounds(142, 63, 60, 17);
		contentPane.add(lblNote2);
		
		txtNote2 = new JTextField();
		txtNote2.setColumns(10);
		txtNote2.setBounds(193, 61, 48, 21);
		contentPane.add(txtNote2);
		
		JLabel lblNote3 = new JLabel("Nota3");
		lblNote3.setBounds(259, 63, 60, 17);
		contentPane.add(lblNote3);
		
		txtNote3 = new JTextField();
		txtNote3.setColumns(10);
		txtNote3.setBounds(310, 61, 48, 21);
		contentPane.add(txtNote3);
		
		lblResult = new JLabel("Resultado");
		lblResult.setBounds(12, 186, 229, 17);
		contentPane.add(lblResult);
		
		lblResAverage = new JLabel("");
		lblResAverage.setBounds(84, 137, 157, 17);
		contentPane.add(lblResAverage);
		
		lblAverage = new JLabel("Promedio");
		lblAverage.setBounds(12, 137, 60, 17);
		contentPane.add(lblAverage);
		
		btnCalculate = new JButton("Calcular");
		btnCalculate.setBounds(253, 127, 105, 27);
		btnCalculate.addActionListener(this);
		contentPane.add(btnCalculate);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCalculate) {
			
			calculateAverage();
		}

	}

	private void calculateAverage() {
		
		try {
			double n1 = Double.parseDouble(txtNote1.getText());
			double n2 = Double.parseDouble(txtNote2.getText());
			double n3 = Double.parseDouble(txtNote3.getText());
			
			double average = (n1 + n2 + n3)/3;
			
			lblResAverage.setText(average +"");
			
			if (average > 3.5) {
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
		}
		
		
		
	}
}
