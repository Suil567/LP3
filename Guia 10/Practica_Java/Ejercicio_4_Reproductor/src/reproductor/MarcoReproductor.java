package reproductor;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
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
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class MarcoReproductor extends JFrame {

    private static final String RUTA = "musica/pista.wav";

    private final JButton btnReproducir = new JButton("Reproducir");
    private final JButton btnPausar = new JButton("Pausar");
    private final JButton btnReanudar = new JButton("Reanudar");
    private final JLabel lblEstado = new JLabel("Estado: detenido", SwingConstants.CENTER);
    private final JLabel lblTiempo = new JLabel("00:00 / 00:00", SwingConstants.CENTER);
    private final JProgressBar barra = new JProgressBar(0, 1000);

    private Clip clip;
    private boolean enPausa = false;
    private long posicionPausa = 0; // en microsegundos
    private final Timer temporizador = new Timer(200, e -> actualizarProgreso());

    public MarcoReproductor() {
        super("Reproductor de música");

        JPanel panelInfo = new JPanel(new BorderLayout(0, 6));
        panelInfo.setBorder(BorderFactory.createEmptyBorder(14, 14, 6, 14));
        panelInfo.add(lblEstado, BorderLayout.NORTH);
        panelInfo.add(barra, BorderLayout.CENTER);
        panelInfo.add(lblTiempo, BorderLayout.SOUTH);

        JPanel panelBotones = new JPanel(new FlowLayout());
        panelBotones.add(btnReproducir);
        panelBotones.add(btnPausar);
        panelBotones.add(btnReanudar);

        add(panelInfo, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        ManejadorBotones manejador = new ManejadorBotones();
        btnReproducir.addActionListener(manejador);
        btnPausar.addActionListener(manejador);
        btnReanudar.addActionListener(manejador);

        actualizarBotones(false, false);
    }

    // Clase interna que maneja los tres botones
    private class ManejadorBotones implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent evento) {
            if (evento.getSource() == btnReproducir) {
                reproducir();
            } else if (evento.getSource() == btnPausar) {
                pausar();
            } else {
                reanudar();
            }
        }
    }

    // Reproducir: carga la pista y la inicia desde el principio
    private void reproducir() {
        cerrarClip();
        try (AudioInputStream flujo = AudioSystem.getAudioInputStream(new File(RUTA))) {
            clip = AudioSystem.getClip();
            clip.open(flujo);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException
                | IllegalArgumentException ex) {
            clip = null;
            JOptionPane.showMessageDialog(this,
                    "No se pudo cargar la pista \"" + RUTA + "\".\n" + ex.getMessage(),
                    "Error de audio", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Aviso cuando la pista termina por sí sola
        final Clip actual = clip;
        actual.addLineListener(ev -> {
            if (ev.getType() == LineEvent.Type.STOP) {
                SwingUtilities.invokeLater(() -> alTerminar(actual));
            }
        });

        enPausa = false;
        posicionPausa = 0;
        clip.setMicrosecondPosition(0);
        clip.start();
        temporizador.start();
        lblEstado.setText("Estado: reproduciendo");
        actualizarBotones(true, false);
    }

    // Pausar: guarda la posición actual y detiene el audio
    private void pausar() {
        if (clip != null && clip.isRunning()) {
            enPausa = true;
            posicionPausa = clip.getMicrosecondPosition();
            clip.stop();
            lblEstado.setText("Estado: en pausa");
            actualizarBotones(false, true);
        }
    }

    // Reanudar: continúa desde la posición donde se pausó
    private void reanudar() {
        if (clip != null && enPausa) {
            enPausa = false;
            clip.setMicrosecondPosition(posicionPausa);
            clip.start();
            lblEstado.setText("Estado: reproduciendo");
            actualizarBotones(true, false);
        }
    }

    // Se ejecuta cuando el Clip se detiene; solo importa si no fue por una pausa
    private void alTerminar(Clip origen) {
        if (origen == clip && !enPausa) {
            temporizador.stop();
            barra.setValue(1000);
            lblEstado.setText("Estado: pista finalizada");
            actualizarBotones(false, false);
        }
    }

    private void cerrarClip() {
        temporizador.stop();
        if (clip != null) {
            Clip anterior = clip;
            clip = null;
            anterior.stop();
            anterior.close();
        }
        barra.setValue(0);
        lblTiempo.setText("00:00 / 00:00");
    }

    // Activa o desactiva los botones según el estado de la reproducción
    private void actualizarBotones(boolean puedePausar, boolean puedeReanudar) {
        btnReproducir.setEnabled(true);
        btnPausar.setEnabled(puedePausar);
        btnReanudar.setEnabled(puedeReanudar);
    }

    private void actualizarProgreso() {
        if (clip != null && clip.isOpen() && clip.getMicrosecondLength() > 0) {
            long actual = clip.getMicrosecondPosition();
            long total = clip.getMicrosecondLength();
            barra.setValue((int) (1000.0 * actual / total));
            lblTiempo.setText(formatear(actual) + " / " + formatear(total));
        }
    }

    private String formatear(long microsegundos) {
        long segundos = microsegundos / 1_000_000;
        return String.format("%02d:%02d", segundos / 60, segundos % 60);
    }
}
