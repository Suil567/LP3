package tv;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JPanel;

// Dibuja el televisor según el estado del receptor
public class PanelTelevisor extends JPanel {

    private static final Color[] COLORES = {
        new Color(52, 101, 164), new Color(78, 154, 6), new Color(196, 160, 0), new Color(164, 0, 0),
        new Color(117, 80, 123), new Color(206, 92, 0), new Color(17, 168, 154), new Color(85, 87, 83)
    };

    private final Televisor televisor;

    public PanelTelevisor(Televisor televisor) {
        this.televisor = televisor;
        setPreferredSize(new Dimension(380, 270));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Carcasa y base
        g2.setColor(new Color(40, 40, 40));
        g2.fillRoundRect(20, 15, 340, 210, 24, 24);
        g2.fillRect(150, 225, 80, 14);
        g2.fillRoundRect(110, 237, 160, 10, 10, 10);

        // Pantalla
        int x = 36;
        int y = 30;
        int w = 308;
        int h = 180;
        if (televisor.isEncendido()) {
            g2.setColor(COLORES[(televisor.getCanal() - 1) % COLORES.length]);
            g2.fillRoundRect(x, y, w, h, 10, 10);
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.BOLD, 40));
            String canal = "CANAL " + televisor.getCanal();
            g2.drawString(canal, x + (w - g2.getFontMetrics().stringWidth(canal)) / 2, y + 95);

            // Barra de volumen
            g2.setFont(new Font("Arial", Font.BOLD, 13));
            g2.drawString("VOL", x + 12, y + h - 14);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRect(x + 50, y + h - 25, 200, 12);
            g2.fillRect(x + 50, y + h - 25, 200 * televisor.getVolumen() / Televisor.VOLUMEN_MAXIMO, 12);
            g2.drawString(televisor.getVolumen() + "/" + Televisor.VOLUMEN_MAXIMO, x + 260, y + h - 14);
        } else {
            g2.setColor(new Color(15, 15, 15));
            g2.fillRoundRect(x, y, w, h, 10, 10);
        }
    }
}
