package interfacesPruebas;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JCheckBox;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Ejercicio3 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio3 frame = new Ejercicio3();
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
	public Ejercicio3() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JCheckBox toyota = new JCheckBox("Toyota");
		toyota.setBounds(61, 73, 97, 23);
		contentPane.add(toyota);
		
		JCheckBox honda = new JCheckBox("Honda");
		honda.setBounds(61, 99, 97, 23);
		contentPane.add(honda);
		
		JCheckBox tesla = new JCheckBox("Tesla");
		tesla.setBounds(61, 125, 97, 23);
		contentPane.add(tesla);
		
		JLabel seleccion = new JLabel("");
		seleccion.setBounds(10, 157, 414, 79);
		contentPane.add(seleccion);
		
		JButton botonComprobar = new JButton("Comprobar selección");
		botonComprobar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if (toyota.isSelected() && honda.isSelected() && tesla.isSelected() ) {
					seleccion.setText("");
					seleccion.setText("Has seleccionado Toyota, Honda y Tesla");
				}else if(toyota.isSelected()&& honda.isSelected()) {
					seleccion.setText("");
					seleccion.setText("Has seleccionado Toyota y Honda");
				}else if(honda.isSelected() && tesla.isSelected() ) {
					seleccion.setText("");
					seleccion.setText("Has seleccionado Honda y Tesla");
				}else if(toyota.isSelected() && tesla.isSelected() ) {
					seleccion.setText("");
					seleccion.setText("Has seleccionado Toyota y Tesla");
				}else if (toyota.isSelected()) {
					seleccion.setText("");
					seleccion.setText("Has seleccionado Toyota");
				}else if(honda.isSelected()) {
					seleccion.setText("");
					seleccion.setText("Has seleccionado Honda");
				}else if(tesla.isSelected()) {
					seleccion.setText("");
					seleccion.setText("Has seleccionado Tesla");
				}else{
					seleccion.setText("");
					seleccion.setText("No hay nada seleccionado");
				}
				
			}
		});
		botonComprobar.setBounds(225, 99, 153, 23);
		contentPane.add(botonComprobar);
		
	}
}
