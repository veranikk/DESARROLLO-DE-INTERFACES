package interfacesPruebas;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Ejercicio4 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField usuario;
	private JPasswordField contraseña;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio4 frame = new Ejercicio4();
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
	public Ejercicio4() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Usuario:");
		lblNewLabel.setBounds(36, 41, 81, 14);
		contentPane.add(lblNewLabel);
		
		usuario = new JTextField();
		usuario.setBounds(148, 38, 95, 20);
		contentPane.add(usuario);
		usuario.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Contraseña: ");
		lblNewLabel_1.setBounds(36, 78, 81, 14);
		contentPane.add(lblNewLabel_1);
		
		contraseña = new JPasswordField();
		contraseña.setBounds(148, 75, 95, 20);
		contentPane.add(contraseña);
		
		JLabel mensajeVerificacion = new JLabel("");
		mensajeVerificacion.setBounds(36, 131, 344, 79);
		contentPane.add(mensajeVerificacion);
		
		JButton btnNewButton = new JButton("Verificar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String admin =  usuario.getText();
				char[] psw= contraseña.getPassword();
				
				
				String contraseñaCompleta = String.valueOf(psw);
				
				if(!admin.equals("admin")&&!contraseñaCompleta.equals("1234")) {
					mensajeVerificacion.setText("");
					mensajeVerificacion.setText("El usuario y la password son incorrectos");
				}else if(!contraseñaCompleta.equals("1234")) {
					mensajeVerificacion.setText("");
					mensajeVerificacion.setText("La password introducida no es correcta");
				}else if(!admin.equals("admin")) {
					mensajeVerificacion.setText("");
					mensajeVerificacion.setText("El usuario introducido no es correcto");
				}else {
					mensajeVerificacion.setText("Usuario y contraseña correctos");
				}
			}
		});
		btnNewButton.setBounds(291, 56, 89, 23);
		contentPane.add(btnNewButton);
		
		
	}
}
