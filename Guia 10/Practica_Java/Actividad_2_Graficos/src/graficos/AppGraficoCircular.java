package graficos;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Arc2D;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

// Aplicación similar (gráficos avanzados): gráfico circular con Graphics2D,
// animación con Timer e interacción con el ratón y el teclado
public class AppGraficoCircular extends JPanel {

    private final String[] categorias = {"Alimentos", "Bebidas", "Limpieza", "Otros"};
    private final int[] ventas = {45, 30, 15, 10};
    private final Color[] colores = {
        new Color(66, 133, 244), new Color(52, 168, 83),
        new Color(251, 188, 5), new Color(234, 67, 53)
    };

    private double progreso = 0;   // de 0 a 1, controla la animación de entrada
    private int seleccionado = -1; // porción resaltada (-1 = ninguna)
    private final Timer animacion;

    // Geometría del gráfico
    private final int x0 = 40;
    private final int y0 = 60;
    private final int diametro = 250;

    public AppGraficoCircular() {
        setPreferredSize(new Dimension(640, 420));
        setFocusable(true);

        animacion = new Timer(20, e -> {
            progreso += 0.025;
            if (progreso >= 1) {
                progreso = 1;
                ((Timer) e.getSource()).stop();
            }
            repaint();
        });
        animacion.start();

        // Ratón: al hacer clic se resalta la porción que está bajo el puntero
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                requestFocusInWindow();
                seleccionado = porcionEn(e.getX(), e.getY());
                repaint();
            }
        });

        // Teclado: flechas cambian la selección, ESC la quita y R repite la animación
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int n = ventas.length;
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_RIGHT:
                        seleccionado = (seleccionado + 1) % n;
                        break;
                    case KeyEvent.VK_LEFT:
                        seleccionado = (seleccionado <= 0) ? n - 1 : seleccionado - 1;
                        break;
                    case KeyEvent.VK_ESCAPE:
                        seleccionado = -1;
                        break;
                    case KeyEvent.VK_R:
                        progreso = 0;
                        animacion.restart();
                        break;
                    default:
                        break;
                }
                repaint();
            }
        });
    }

    private int total() {
        int suma = 0;
        for (int v : ventas) {
            suma += v;
        }
        return suma;
    }

    // Devuelve el índice de la porción donde se hizo clic, o -1 si fue fuera del círculo
    private int porcionEn(int mx, int my) {
        double cx = x0 + diametro / 2.0;
        double cy = y0 + diametro / 2.0;
        double dx = mx - cx;
        double dy = cy - my;
        if (Math.sqrt(dx * dx + dy * dy) > diametro / 2.0) {
            return -1;
        }
        // Ángulo medido en sentido horario desde la parte superior
        double theta = (90 - Math.toDegrees(Math.atan2(dy, dx)) + 360) % 360;
        double acumulado = 0;
        for (int i = 0; i < ventas.length; i++) {
            acumulado += ventas[i] * 360.0 / total();
            if (theta < acumulado) {
                return i;
            }
        }
        return -1;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Fondo con degradado
        g2.setPaint(new GradientPaint(0, 0, Color.WHITE, 0, getHeight(), new Color(215, 230, 250)));
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Título
        g2.setColor(Color.DARK_GRAY);
        g2.setFont(new Font("Arial", Font.BOLD, 18));
        g2.drawString("Ventas por categoría", 40, 35);

        // Porciones del gráfico (sentido horario, empezando arriba)
        double inicio = 90;
        for (int i = 0; i < ventas.length; i++) {
            double extension = ventas[i] * 360.0 / total() * progreso;
            double px = x0;
            double py = y0;
            if (i == seleccionado) {
                // La porción seleccionada se separa un poco del centro
                double medio = Math.toRadians(inicio - extension / 2);
                px += Math.cos(medio) * 14;
                py -= Math.sin(medio) * 14;
            }
            Arc2D.Double porcion = new Arc2D.Double(px, py, diametro, diametro, inicio, -extension, Arc2D.PIE);
            g2.setPaint(colores[i]);
            g2.fill(porcion);
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(2f));
            g2.draw(porcion);
            inicio -= extension;
        }

        // Leyenda con los porcentajes
        g2.setFont(new Font("Arial", Font.PLAIN, 14));
        for (int i = 0; i < categorias.length; i++) {
            int y = 110 + i * 38;
            g2.setColor(colores[i]);
            g2.fillRoundRect(340, y, 22, 22, 6, 6);
            g2.setColor(i == seleccionado ? Color.BLACK : Color.DARK_GRAY);
            g2.setFont(new Font("Arial", i == seleccionado ? Font.BOLD : Font.PLAIN, 14));
            g2.drawString(categorias[i] + ": " + ventas[i] + "%", 372, y + 17);
        }

        // Mensajes de ayuda e información
        g2.setFont(new Font("Arial", Font.PLAIN, 12));
        g2.setColor(Color.GRAY);
        g2.drawString("Clic o flechas (←/→) para resaltar, ESC para quitar, R para repetir la animación.",
                40, 385);
        g2.setFont(new Font("Arial", Font.BOLD, 14));
        g2.setColor(Color.BLACK);
        if (seleccionado >= 0) {
            g2.drawString("Seleccionado: " + categorias[seleccionado] + " (" + ventas[seleccionado] + "%)",
                    40, 408);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Gráfico circular con Graphics2D");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            AppGraficoCircular panel = new AppGraficoCircular();
            frame.add(panel);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            panel.requestFocusInWindow();
        });
    }
}
