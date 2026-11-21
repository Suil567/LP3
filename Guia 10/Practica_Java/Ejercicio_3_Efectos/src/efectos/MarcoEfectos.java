package efectos;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class MarcoEfectos extends JFrame {

    private final JButton btnAplausos = new JButton("Aplausos");
    private final JButton btnCampana = new JButton("Campana");
    private final JButton btnExplosion = new JButton("Explosión");
    private final JLabel lblEstado = new JLabel("Seleccione un efecto de sonido", SwingConstants.CENTER);

    public MarcoEfectos() {
        super("Reproductor de efectos de sonido");

        // Un botón por cada efecto
        JPanel panelBotones = new JPanel(new GridLayout(1, 3, 10, 10));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));
        Font fuente = new Font("Arial", Font.BOLD, 16);
        for (JButton boton : new JButton[] {btnAplausos, btnCampana, btnExplosion}) {
            boton.setFont(fuente);
            panelBotones.add(boton);
        }

        lblEstado.setBorder(BorderFactory.createEmptyBorder(5, 5, 12, 5));

        add(panelBotones, BorderLayout.CENTER);
        add(lblEstado, BorderLayout.SOUTH);

        // Cada botón tiene su propio manejador con el nombre y el archivo de su sonido
        btnAplausos.addActionListener(new ManejadorEfecto("Aplausos", "sonidos/aplausos.wav"));
        btnCampana.addActionListener(new ManejadorEfecto("Campana", "sonidos/campana.wav"));
        btnExplosion.addActionListener(new ManejadorEfecto("Explosión", "sonidos/explosion.wav"));
    }

    // Clase interna que reproduce el sonido asociado al botón presionado
    private class ManejadorEfecto implements ActionListener {

        private final String nombre;
        private final String ruta;

        ManejadorEfecto(String nombre, String ruta) {
            this.nombre = nombre;
            this.ruta = ruta;
        }

        @Override
        public void actionPerformed(ActionEvent evento) {
            reproducir(nombre, ruta);
        }
    }

    // Carga el archivo WAV en un Clip y lo reproduce
    private void reproducir(String nombre, String ruta) {
        try (AudioInputStream flujo = AudioSystem.getAudioInputStream(new File(ruta))) {
            Clip clip = AudioSystem.getClip();
            clip.open(flujo);

            // Al terminar el sonido se libera el Clip y se actualiza el mensaje
            clip.addLineListener(ev -> {
                if (ev.getType() == LineEvent.Type.STOP) {
                    clip.close();
                    SwingUtilities.invokeLater(() -> lblEstado.setText("Seleccione un efecto de sonido"));
                }
            });

            lblEstado.setText("Reproduciendo: " + nombre);
            clip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException
                | IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo reproducir \"" + nombre + "\".\nArchivo: " + ruta + "\n" + ex.getMessage(),
                    "Error de audio", JOptionPane.ERROR_MESSAGE);
        }
    }
}
