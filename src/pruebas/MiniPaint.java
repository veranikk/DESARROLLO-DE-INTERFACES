package pruebas;

import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.Stack;
import javax.imageio.ImageIO;
import javax.swing.*;

public class MiniPaint {

    // Variables globales
    static BufferedImage lienzo;
    static Graphics2D g2d;
    static Color colorActual = Color.BLACK;
    static String herramienta = "LAPIZ";
    static int grosor = 5;
    static String estiloPincel = "REDONDO";
    static int xAnterior, yAnterior;

    // Stacks para deshacer/rehacer
    static Stack<BufferedImage> undoStack = new Stack<>();
    static Stack<BufferedImage> redoStack = new Stack<>();

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                // Crear frame
                JFrame frame = new JFrame("MiniPaint con Deshacer/Rehacer");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setBounds(100, 100, 900, 600);

                // Crear lienzo
                lienzo = new BufferedImage(900, 600, BufferedImage.TYPE_INT_ARGB);
                g2d = lienzo.createGraphics();
                g2d.setColor(Color.WHITE);
                g2d.fillRect(0, 0, 900, 600);
                g2d.setColor(colorActual);

                // Panel de dibujo
                JPanel panelDibujo = new JPanel() {
                    @Override
                    protected void paintComponent(Graphics g) {
                        super.paintComponent(g);
                        g.drawImage(lienzo, 0, 0, null);
                    }
                };

                // Guardar estado inicial
                undoStack.push(copyImage(lienzo));

                // Listeners para dibujar
                panelDibujo.addMouseListener(new MouseAdapter() {
                    public void mousePressed(MouseEvent e) {
                        xAnterior = e.getX();
                        yAnterior = e.getY();
                    }
                    public void mouseReleased(MouseEvent e) {
                        // Al soltar el mouse, guardar estado para deshacer
                        undoStack.push(copyImage(lienzo));
                        redoStack.clear(); // borrar redo al dibujar algo nuevo
                    }
                });

                panelDibujo.addMouseMotionListener(new MouseMotionAdapter() {
                    public void mouseDragged(MouseEvent e) {
                        int x = e.getX();
                        int y = e.getY();

                        Color color = herramienta.equals("GOMA") ? Color.WHITE : colorActual;
                        g2d.setColor(color);
                        g2d.setStroke(new BasicStroke(grosor, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

                        if (herramienta.equals("LAPIZ") || herramienta.equals("GOMA")) {
                            g2d.drawLine(xAnterior, yAnterior, x, y);
                        } else if (herramienta.equals("PINCEL")) {
                            int tamaño = grosor * 2;
                            switch (estiloPincel) {
                                case "REDONDO":
                                    g2d.fillOval(x - tamaño / 2, y - tamaño / 2, tamaño, tamaño);
                                    break;
                                case "CUADRADO":
                                    g2d.fillRect(x - tamaño / 2, y - tamaño / 2, tamaño, tamaño);
                                    break;
                                case "PUNTEADO":
                                    if (Math.random() > 0.5) g2d.fillOval(x, y, tamaño / 2, tamaño / 2);
                                    break;
                            }
                        }

                        xAnterior = x;
                        yAnterior = y;
                        panelDibujo.repaint();
                    }
                });

                frame.add(panelDibujo, BorderLayout.CENTER);

                // Barra de menú
                JMenuBar barra = new JMenuBar();

                // Deshacer/Rehacer
                JButton btnDeshacer = new JButton("\u21A9"); // flecha izquierda
                JButton btnRehacer = new JButton("\u21AA"); // flecha derecha

                btnDeshacer.addActionListener(e -> {
                    if (undoStack.size() > 1) {
                        redoStack.push(undoStack.pop());
                        lienzo = copyImage(undoStack.peek());
                        g2d = lienzo.createGraphics();
                        panelDibujo.repaint();
                    }
                });

                btnRehacer.addActionListener(e -> {
                    if (!redoStack.isEmpty()) {
                        lienzo = redoStack.pop();
                        g2d = lienzo.createGraphics();
                        undoStack.push(copyImage(lienzo));
                        panelDibujo.repaint();
                    }
                });

                barra.add(btnDeshacer);
                barra.add(btnRehacer);

                // Menú Archivo
                JMenu menuArchivo = new JMenu("Archivo");
                JMenuItem nuevo = new JMenuItem("Nuevo");
                JMenuItem guardar = new JMenuItem("Guardar");

                nuevo.addActionListener(e -> {
                    g2d.setColor(Color.WHITE);
                    g2d.fillRect(0, 0, lienzo.getWidth(), lienzo.getHeight());
                    g2d.setColor(colorActual);
                    panelDibujo.repaint();
                    undoStack.push(copyImage(lienzo));
                    redoStack.clear();
                });

                guardar.addActionListener(e -> {
                    try {
                        JFileChooser chooser = new JFileChooser();
                        if (chooser.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION) {
                            File archivo = chooser.getSelectedFile();
                            ImageIO.write(lienzo, "png", new File(archivo.getAbsolutePath() + ".png"));
                            JOptionPane.showMessageDialog(frame, "Imagen guardada correctamente.");
                        }
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frame, "Error al guardar la imagen.");
                    }
                });

                menuArchivo.add(nuevo);
                menuArchivo.add(guardar);

                // Menú Herramientas
                JMenu menuHerramientas = new JMenu("Herramientas");
                JMenuItem lapiz = new JMenuItem("Lápiz");
                JMenuItem pincel = new JMenuItem("Pincel");
                JMenuItem goma = new JMenuItem("Goma de borrar");

                lapiz.addActionListener(e -> herramienta = "LAPIZ");
                pincel.addActionListener(e -> {
                    herramienta = "PINCEL";
                    Object[] opciones = {"REDONDO", "CUADRADO", "PUNTEADO"};
                    estiloPincel = (String) JOptionPane.showInputDialog(frame, "Selecciona tipo de pincel:",
                            "Pinceles", JOptionPane.PLAIN_MESSAGE, null, opciones, estiloPincel);
                });
                goma.addActionListener(e -> herramienta = "GOMA");

                menuHerramientas.add(lapiz);
                menuHerramientas.add(pincel);
                menuHerramientas.add(goma);

                // Menú Colores
                JMenu menuColores = new JMenu("Colores");
                JMenuItem seleccionarColor = new JMenuItem("Seleccionar color");
                seleccionarColor.addActionListener(e -> {
                    Color colorElegido = JColorChooser.showDialog(frame, "Elige un color", colorActual);
                    if (colorElegido != null) colorActual = colorElegido;
                });
                menuColores.add(seleccionarColor);

                // Menú Grosor con slider
                JMenu menuGrosor = new JMenu("Grosor");
                JSlider sliderGrosor = new JSlider(1, 50, grosor);
                sliderGrosor.setMajorTickSpacing(10);
                sliderGrosor.setMinorTickSpacing(1);
                sliderGrosor.setPaintTicks(true);
                sliderGrosor.setPaintLabels(true);
                sliderGrosor.addChangeListener(e -> grosor = sliderGrosor.getValue());
                menuGrosor.add(sliderGrosor);

                // Añadir menús a la barra
                barra.add(menuArchivo);
                barra.add(menuHerramientas);
                barra.add(menuColores);
                barra.add(menuGrosor);

                frame.setJMenuBar(barra);
                frame.setVisible(true);

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    // Método para copiar la imagen (para deshacer/rehacer)
    private static BufferedImage copyImage(BufferedImage src) {
        BufferedImage copy = new BufferedImage(src.getWidth(), src.getHeight(), src.getType());
        Graphics2D g = copy.createGraphics();
        g.drawImage(src, 0, 0, null);
        g.dispose();
        return copy;
    }
}
