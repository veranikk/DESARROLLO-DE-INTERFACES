package pruebas;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.imageio.ImageIO;
import javax.swing.JColorChooser;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JMenuBar;
import java.awt.event.MouseMotionAdapter;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.IOException;
import java.awt.event.MouseEvent;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JSlider;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class PruebaPractica_DesarrolloDeInterfaces_RA1MiniPaint_VERA extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	/**
	 * Definimos variables aquí para poder usarlas en todo el código
	 * -Color inicial que será negro
	 * -Clase graphics usada para todo el tema dibujos
	 * -JPanel para usarlo antes de inicializar la variable
	 */
	private Color colorInicio= Color.BLACK;
	private Graphics2D g;
	private JPanel panelDibujo;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PruebaPractica_DesarrolloDeInterfaces_RA1MiniPaint_VERA frame = new PruebaPractica_DesarrolloDeInterfaces_RA1MiniPaint_VERA();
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
	public PruebaPractica_DesarrolloDeInterfaces_RA1MiniPaint_VERA() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		
		/**
		 * Creamos un Menú donde aparecerán varias opciones:
		 * -Archivo: contiene Nuevo y Guardar
		 * -Dibujar: contiene Grosor y un Slider para cambiar el grosor del trazo
		 * -Colores: contiene varios colores y una opción de elegir tu propio color
		 */
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnArchivo = new JMenu("Archivo");
		menuBar.add(mnArchivo);
		
		JMenuItem mnNuevo = new JMenuItem("Nuevo");
		mnNuevo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//con el método repaint se reinicia el panel
				panelDibujo.repaint();
			}
		});
		mnArchivo.add(mnNuevo);
		
		JMenuItem mnGuardar = new JMenuItem("Guardar");
		mnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				/**
				 * En mi casa con poner ImageIO.write(panel, "png", newFile(archivo.getAbsolutePath()+ ".png"
				 * funcionaba pero aquí no me coge el panelDibujo que es donde está el dibujo y dice que lo pase
				 * a renderedImage
				 * 
				 * JFileChooser chooser = new JFileChooser();
				 * if (chooser.showSaveDialog(getParent()) == JFileChooser.APPROVE_OPTION){
				 * 	File archivo = chooser.getSelectedFile();
				 * 		try {
				 * 			ImageIO.write((RenderedImage) panelDibujo, "png", new File(archivo.getAbsolutePath() + ".png"));
				 * 		} catch (IOException e1) {
				 * 		// TODO Auto-generated catch block
				 * 		e1.printStackTrace();
				 * 		}
				 * 		JOptionPane.showMessageDialog( getParent(), "Imagen guardada correctamente.");
				 * }
                 */
			}
		});
		mnArchivo.add(mnGuardar);
		
		JMenu mnDibujar = new JMenu("Dibujar");
		menuBar.add(mnDibujar);
		
		JMenuItem mnGrosor = new JMenuItem("Grosor");
		mnDibujar.add(mnGrosor);
		
		/**
		 * Creamos un Slider para cambiar el grosor del trazo
		 * -Valor mínimo 1
		 * -Valor máximo 20
		 * -Por defecto le ponemos un valor de 5
		 */
		JSlider slider = new JSlider();
		slider.setSnapToTicks(true);
		slider.setPaintLabels(true);
		slider.setValue(5);
		slider.setPaintTicks(true);
		slider.setMinimum(1);
		slider.setMaximum(20);
		mnDibujar.add(slider);
		
		JMenu mnColores = new JMenu("Colores");
		menuBar.add(mnColores);
		
		JMenuItem mnElegirColor = new JMenuItem("Elegir color");
		mnElegirColor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				/**
				 * creamos un objeto color y con el JColorChooser iniciamos un
				 * cuadro de dialogo para seleccionar el color que se quiera
				 * y le damos el valor del nuevo color al color inicial
				 */
				Color color = JColorChooser.showDialog(null, "Color", colorInicio);
				colorInicio= color;
			}
		});
		mnColores.add(mnElegirColor);
		
		JMenuItem mnRojo = new JMenuItem("Rojo");
		mnRojo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//creamos un objeto color rojo y se lo damos al color de inicio
				Color color = Color.RED;
				colorInicio= color;
			}
		});
		mnColores.add(mnRojo);
		
		JMenuItem mnAzul = new JMenuItem("Azul");
		mnAzul.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//creamos un objeto color azul y se lo damos al color de inicio
				Color color = Color.BLUE;
				colorInicio= color;
			}
		});
		mnColores.add(mnAzul);
		
		JMenuItem mnNegro = new JMenuItem("Negro");
		mnNegro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//creamos un objeto color negro y se lo damos al color de inicio
				Color color = Color.BLACK;
				colorInicio= color;
			}
		});
		mnColores.add(mnNegro);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		panelDibujo = new JPanel();
		panelDibujo.addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseDragged(MouseEvent e) {
				/**
				 * creamos una variable int para guardar el grosor del trazo elegido en el slider
				 * con el .getGraphics nos deja dibujar en el componente escogido
				 * y le damos el color de inicio que marcamos al principio del código y hacemos 
				 * que el trazo sea ovalado cogiendo x e y del mouse y el grosor del slider
				 */
				int grosor = (Integer) slider.getValue();
				g = (Graphics2D) panelDibujo.getGraphics();
				g.setColor(colorInicio);
				g.fillOval(e.getX(), e.getY(), grosor, grosor); 
			}
		});
		panelDibujo.setBounds(0, 0, 434, 239);
		contentPane.add(panelDibujo);
	}

}
