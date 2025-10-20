package interfacesPruebas;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JSpinner;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JSlider;
import javax.swing.JLabel;
import javax.swing.event.ChangeListener;
import javax.swing.event.ChangeEvent;
import javax.swing.SpinnerNumberModel;

public class Ejercicio6 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextArea textArea;
	private JSpinner spinner;
	private JSlider slider;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio6 frame = new Ejercicio6();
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
	public Ejercicio6() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 11, 414, 157);
		contentPane.add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
		
		spinner = new JSpinner();
		spinner.setModel(new SpinnerNumberModel(0, 0, 100, 1));
		spinner.setBounds(96, 207, 58, 43);
		spinner.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				int valor= (int) spinner.getValue();
				if (slider.getValue() != valor) {
					slider.setValue(valor);
				}
				textArea.setFont(textArea.getFont().deriveFont((float)valor));
			}
		});
		contentPane.add(spinner);
		
		slider = new JSlider();
		slider.setMinimum(0);
		slider.setMaximum(100);
		slider.setPaintTicks(true);
		slider.setPaintLabels(true);
		slider.setMajorTickSpacing(10);
		slider.setValue(0);
		slider.setBounds(181, 207, 200, 43);
		slider.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				int valor= slider.getValue();
				if ((int) spinner.getValue() != valor) {
					spinner.setValue(valor);
				}
				textArea.setFont(textArea.getFont().deriveFont((float)valor));
			}
		});
		contentPane.add(slider);
		
		JLabel lblNewLabel = new JLabel("Cambia el tamaño de la fuente");
		lblNewLabel.setBounds(113, 182, 274, 14);
		contentPane.add(lblNewLabel);	
		
		
	}
}
