package pruebas;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

public class MiniPaint2 {

    //Variables globales
    static JFrame frame;
    static JPanel panel;
    static Color color = Color.BLACK;
    static String forma = "Libre";
    static JSpinner spinner;
    static List<ShapeData> shapes = new ArrayList<ShapeData>(); //Lista de formas dibujadas
    static int startX, startY, endX, endY;
    static boolean drawing = false;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                frame = new JFrame("MiniPaint Simple");
                frame.setBounds(100, 100, 600, 400);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setLayout(null);

                //Panel de dibujo
                panel = new JPanel() {
                    public void paintComponent(Graphics g) {
                        super.paintComponent(g); //Limpiar panel
                        drawShapes(g); //Dibujar todas las formas guardadas
                        drawPreview(g); //Dibujar forma actual mientras arrastra
                    }
                };
                panel.setBounds(0, 0, 584, 361);
                panel.setBackground(Color.WHITE);
                frame.add(panel);

                //Spinner de grosor
                spinner = new JSpinner(new SpinnerNumberModel(3, 1, 50, 1));
                spinner.setBounds(500, 5, 60, 25);
                frame.add(spinner);

                //Menú
                JMenuBar menuBar = new JMenuBar();
                frame.setJMenuBar(menuBar);

                //Menú Archivo
                JMenu mnArchivo = new JMenu("Archivo");
                menuBar.add(mnArchivo);
                JMenuItem mntmNuevo = new JMenuItem("Nuevo");
                mntmNuevo.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        shapes.clear();
                        panel.repaint();
                    }
                });
                mnArchivo.add(mntmNuevo);

                //Menú Pintar
                JMenu mnPintar = new JMenu("Pintar");
                menuBar.add(mnPintar);
                JMenuItem mntmColor = new JMenuItem("Color");
                mntmColor.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        color = Color.BLACK;
                    }
                });
                mnPintar.add(mntmColor);

                //Menú Formas
                JMenu mnFormas = new JMenu("Formas");
                menuBar.add(mnFormas);
                JMenuItem libre = new JMenuItem("Libre");
                libre.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) { forma = "Libre"; }
                });
                JMenuItem linea = new JMenuItem("Linea");
                linea.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) { forma = "Linea"; }
                });
                JMenuItem cuadrado = new JMenuItem("Cuadrado");
                cuadrado.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) { forma = "Cuadrado"; }
                });
                JMenuItem circulo = new JMenuItem("Circulo");
                circulo.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) { forma = "Circulo"; }
                });
                mnFormas.add(libre); mnFormas.add(linea); mnFormas.add(cuadrado); mnFormas.add(circulo);

                //Eventos del mouse
                panel.addMouseListener(new MouseAdapter() {
                    public void mousePressed(MouseEvent e) {
                        startX = e.getX(); startY = e.getY(); //Guardar inicio
                        drawing = true; //Empezar a dibujar
                        if (forma.equals("Libre")) addShape(startX, startY, startX, startY); //Dibujo libre añade puntos
                    }
                    public void mouseReleased(MouseEvent e) {
                        endX = e.getX(); endY = e.getY(); //Guardar fin
                        if (!forma.equals("Libre")) addShape(startX, startY, endX, endY); //Añadir forma final
                        drawing = false; //Terminar dibujo
                        panel.repaint(); //Repintar panel
                    }
                });

                panel.addMouseMotionListener(new MouseMotionAdapter() {
                    public void mouseDragged(MouseEvent e) {
                        endX = e.getX(); endY = e.getY(); //Actualizar fin mientras arrastra
                        if (forma.equals("Libre")) addShape(endX, endY, endX, endY); //Dibujar puntos libres
                        panel.repaint(); //Repintar cada vez
                    }
                });

                frame.setVisible(true); //Mostrar ventana
            }
        });
    }

    //Añadir una forma a la lista
    static void addShape(int x1, int y1, int x2, int y2) {
        shapes.add(new ShapeData(x1, y1, x2, y2, color, forma, ((Integer)spinner.getValue()).intValue()));
    }

    //Dibujar todas las formas guardadas
    static void drawShapes(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        for (int i = 0; i < shapes.size(); i++) {
            ShapeData s = shapes.get(i);
            g2.setColor(s.color);                     
            g2.setStroke(new BasicStroke(s.grosor));
            if (s.forma.equals("Libre")) {
            	g2.fillOval(s.startX, s.startY, s.grosor, s.grosor);
            }else if (s.forma.equals("Linea")) {
            	g2.drawLine(s.startX, s.startY, s.endX, s.endY);
            }else if (s.forma.equals("Cuadrado")) {
                int lado = Math.max(Math.abs(s.endX - s.startX), Math.abs(s.endY - s.startY));
                g2.drawRect(Math.min(s.startX, s.endX), Math.min(s.startY, s.endY), lado, lado);
            } else if (s.forma.equals("Circulo")) {
                int diam = Math.max(Math.abs(s.endX - s.startX), Math.abs(s.endY - s.startY));
                g2.drawOval(Math.min(s.startX, s.endX), Math.min(s.startY, s.endY), diam, diam);
            }
        }
    }

    //Dibujar la forma mientras arrastra
    static void drawPreview(Graphics g) {
        if (!drawing || forma.equals("Libre")) return; //Solo preview para formas
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(color);
        g2.setStroke(new BasicStroke(((Integer)spinner.getValue()).intValue())); //Grosor
        if (forma.equals("Linea")) g2.drawLine(startX, startY, endX, endY);
        else if (forma.equals("Cuadrado")) {
            int lado = Math.max(Math.abs(endX - startX), Math.abs(endY - startY));
            g2.drawRect(Math.min(startX, endX), Math.min(startY, endY), lado, lado);
        } else if (forma.equals("Circulo")) {
            int diam = Math.max(Math.abs(endX - startX), Math.abs(endY - startY));
            g2.drawOval(Math.min(startX, endX), Math.min(startY, endY), diam, diam);
        }
    }
}

//Clase para almacenar cada forma dibujada
class ShapeData {
    int startX, startY, endX, endY, grosor; //Coordenadas y grosor
    Color color; //Color de la forma
    String forma; //Tipo de forma
    ShapeData(int x1,int y1,int x2,int y2, Color c, String f, int g) {
        startX=x1; startY=y1; endX=x2; endY=y2; color=c; forma=f; grosor=g; //Guardar datos
    }
}
