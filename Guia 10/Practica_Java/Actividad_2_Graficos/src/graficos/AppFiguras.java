package graficos;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

// Aplicación similar (gráficos simples): una escena dibujada solo con métodos de Graphics
public class AppFiguras extends JPanel {

    public AppFiguras() {
        setPreferredSize(new Dimension(520, 420));
        setBackground(new Color(240, 240, 240));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Cielo y pasto (fillRect)
        g.setColor(new Color(135, 206, 235));
        g.fillRect(0, 0, 520, 250);
        g.setColor(new Color(70, 160, 70));
        g.fillRect(0, 250, 520, 170);

        // Arco iris (drawArc)
        Color[] arco = {Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN};
        for (int i = 0; i < arco.length; i++) {
            g.setColor(arco[i]);
            g.drawArc(20 + i * 8, 40 + i * 8, 200 - i * 16, 160 - i * 16, 0, 180);
        }

        // Sol (fillOval) con sus rayos (drawLine)
        g.setColor(Color.YELLOW);
        g.fillOval(400, 30, 70, 70);
        g.setColor(Color.ORANGE);
        for (int i = 0; i < 8; i++) {
            double angulo = i * Math.PI / 4;
            int x1 = 435 + (int) (Math.cos(angulo) * 42);
            int y1 = 65 + (int) (Math.sin(angulo) * 42);
            int x2 = 435 + (int) (Math.cos(angulo) * 58);
            int y2 = 65 + (int) (Math.sin(angulo) * 58);
            g.drawLine(x1, y1, x2, y2);
        }

        // Nube (varios fillOval)
        g.setColor(Color.WHITE);
        g.fillOval(260, 40, 60, 30);
        g.fillOval(285, 28, 60, 40);
        g.fillOval(315, 42, 55, 28);

        // Casa: cuerpo (fillRect + drawRect), techo (fillPolygon), chimenea
        g.setColor(new Color(230, 190, 120));
        g.fillRect(100, 170, 160, 110);
        g.setColor(Color.BLACK);
        g.drawRect(100, 170, 160, 110);
        g.setColor(new Color(150, 60, 50));
        g.fillPolygon(new int[] {90, 180, 270}, new int[] {170, 100, 170}, 3);
        g.fillRect(215, 115, 18, 35);

        // Puerta (fillRoundRect) y ventana (fillRect + drawLine)
        g.setColor(new Color(110, 70, 30));
        g.fillRoundRect(165, 220, 40, 60, 10, 10);
        g.setColor(new Color(190, 230, 250));
        g.fillRect(115, 195, 35, 35);
        g.setColor(Color.BLACK);
        g.drawRect(115, 195, 35, 35);
        g.drawLine(132, 195, 132, 230);
        g.drawLine(115, 212, 150, 212);

        // Camino (drawPolyline)
        g.setColor(new Color(120, 90, 50));
        g.drawPolyline(new int[] {185, 200, 170, 210, 180},
                new int[] {282, 310, 335, 360, 395}, 5);

        // Árbol: tronco y copa
        g.setColor(new Color(100, 65, 30));
        g.fillRect(340, 210, 20, 70);
        g.setColor(new Color(30, 110, 40));
        g.fillOval(310, 145, 80, 80);
        g.fillOval(320, 120, 60, 60);

        // Pacman (fillArc) con su ojo
        g.setColor(Color.YELLOW);
        g.fillArc(430, 300, 70, 70, 30, 300);
        g.setColor(Color.BLACK);
        g.fillOval(455, 312, 8, 8);

        // Recuadro de texto: clearRect, drawRoundRect, drawChars y drawString
        g.clearRect(20, 330, 190, 60);
        g.setColor(Color.DARK_GRAY);
        g.drawRoundRect(20, 330, 190, 60, 15, 15);
        char[] sigla = {'U', 'C', 'S', 'M'};
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.drawChars(sigla, 0, sigla.length, 35, 355);
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.drawString("Escena con la clase Graphics", 35, 378);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Figuras con Graphics");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new AppFiguras());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
