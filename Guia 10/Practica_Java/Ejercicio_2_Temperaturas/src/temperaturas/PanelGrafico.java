package temperaturas;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JPanel;

// Panel donde se dibuja el gráfico de líneas de la temperatura semanal
public class PanelGrafico extends JPanel {

    private static final String[] DIAS = {"Lun", "Mar", "Mié", "Jue", "Vie", "Sáb", "Dom"};

    private double[] temperaturas; // null mientras no se haya pulsado "Mostrar Gráfico"

    public PanelGrafico() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(620, 320));
    }

    public void setTemperaturas(double[] temperaturas) {
        this.temperaturas = temperaturas;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        g2.setFont(new Font("Arial", Font.BOLD, 15));
        g2.setColor(Color.DARK_GRAY);
        g2.drawString("Temperatura diaria de la semana (°C)", 20, 25);

        if (temperaturas == null) {
            g2.setFont(new Font("Arial", Font.PLAIN, 13));
            g2.setColor(Color.GRAY);
            g2.drawString("Ingrese las temperaturas y presione \"Mostrar Gráfico\".", 160, getHeight() / 2);
            return;
        }

        // Márgenes y área de dibujo
        int izq = 55;
        int der = 25;
        int arriba = 45;
        int abajo = 45;
        int ancho = getWidth() - izq - der;
        int alto = getHeight() - arriba - abajo;

        // Rango del eje Y: múltiplos de 5 con un poco de margen
        double min = temperaturas[0];
        double max = temperaturas[0];
        for (double t : temperaturas) {
            min = Math.min(min, t);
            max = Math.max(max, t);
        }
        int minEje = (int) Math.floor(min / 5.0) * 5 - 5;
        int maxEje = (int) Math.ceil(max / 5.0) * 5 + 5;

        // Líneas horizontales de la cuadrícula con sus valores
        g2.setFont(new Font("Arial", Font.PLAIN, 12));
        FontMetrics fm = g2.getFontMetrics();
        for (int valor = minEje; valor <= maxEje; valor += 5) {
            int y = yDe(valor, minEje, maxEje, arriba, alto);
            g2.setColor(new Color(220, 220, 220));
            g2.setStroke(new BasicStroke(1f));
            g2.drawLine(izq, y, izq + ancho, y);
            g2.setColor(Color.DARK_GRAY);
            String etiqueta = String.valueOf(valor);
            g2.drawString(etiqueta, izq - 8 - fm.stringWidth(etiqueta), y + 4);
        }

        // Ejes
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawLine(izq, arriba, izq, arriba + alto);
        g2.drawLine(izq, arriba + alto, izq + ancho, arriba + alto);

        // Coordenadas de cada punto (un punto por día)
        int[] px = new int[7];
        int[] py = new int[7];
        for (int i = 0; i < 7; i++) {
            px[i] = izq + (int) (ancho * (i + 0.5) / 7);
            py[i] = yDe(temperaturas[i], minEje, maxEje, arriba, alto);
        }

        // Línea que conecta los puntos
        g2.setColor(new Color(40, 100, 200));
        g2.setStroke(new BasicStroke(2.5f));
        for (int i = 0; i < 6; i++) {
            g2.drawLine(px[i], py[i], px[i + 1], py[i + 1]);
        }

        // Puntos, valores y nombres de los días
        for (int i = 0; i < 7; i++) {
            g2.setColor(new Color(220, 60, 60));
            g2.fillOval(px[i] - 5, py[i] - 5, 10, 10);

            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.BOLD, 12));
            String valor = String.format("%.1f°", temperaturas[i]);
            g2.drawString(valor, px[i] - fm.stringWidth(valor) / 2, py[i] - 10);

            g2.setFont(new Font("Arial", Font.PLAIN, 12));
            g2.drawString(DIAS[i], px[i] - fm.stringWidth(DIAS[i]) / 2, arriba + alto + 20);
        }
    }

    // Convierte una temperatura en la coordenada Y del panel
    private int yDe(double valor, int minEje, int maxEje, int arriba, int alto) {
        return arriba + alto - (int) ((valor - minEje) / (maxEje - minEje) * alto);
    }
}
