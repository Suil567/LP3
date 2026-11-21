package multimedia;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.io.File;
import java.io.IOException;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JSlider;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.filechooser.FileNameExtensionFilter;

// Aplicación similar (audio): elige un archivo WAV, muestra sus datos, lo reproduce,
// permite detenerlo y cambiar el volumen
public class AppAudioArchivo extends JFrame {

    private final JLabel lblArchivo = new JLabel("Archivo: (ninguno)");
    private final JLabel lblFormato = new JLabel("Formato: -");
    private final JLabel lblDuracion = new JLabel("Duración: -");
    private final JProgressBar barra = new JProgressBar(0, 1000);
    private final JSlider volumen = new JSlider(-30, 6, 0); // en decibelios
    private final JButton btnAbrir = new JButton("Abrir archivo...");
    private final JButton btnReproducir = new JButton("Reproducir");
    private final JButton btnDetener = new JButton("Detener");

    private File archivo;
    private Clip clip;
    private final Timer temporizador = new Timer(100, e -> actualizarBarra());

    public AppAudioArchivo() {
        super("Reproductor de audio WAV");

        JPanel panelInfo = new JPanel(new GridLayout(3, 1, 4, 4));
        panelInfo.setBorder(BorderFactory.createEmptyBorder(10, 12, 5, 12));
        panelInfo.add(lblArchivo);
        panelInfo.add(lblFormato);
        panelInfo.add(lblDuracion);

        volumen.setMajorTickSpacing(12);
        volumen.setMinorTickSpacing(3);
        volumen.setPaintTicks(true);
        volumen.setPaintLabels(true);
        volumen.setBorder(BorderFactory.createTitledBorder("Volumen (dB)"));
        volumen.addChangeListener(e -> aplicarVolumen());

        barra.setStringPainted(false);
        JPanel panelCentro = new JPanel(new BorderLayout(0, 8));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
        panelCentro.add(barra, BorderLayout.NORTH);
        panelCentro.add(volumen, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());
        panelBotones.add(btnAbrir);
        panelBotones.add(btnReproducir);
        panelBotones.add(btnDetener);

        add(panelInfo, BorderLayout.NORTH);
        add(panelCentro, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

        btnAbrir.addActionListener(e -> abrirArchivo());
        btnReproducir.addActionListener(e -> reproducir());
        btnDetener.addActionListener(e -> detener());

        // Si existe el archivo de ejemplo de la práctica, se carga al iniciar
        File ejemplo = new File("sample-3s.wav");
        if (ejemplo.exists()) {
            cargarInformacion(ejemplo);
        }
    }

    private void abrirArchivo() {
        JFileChooser selector = new JFileChooser(new File("."));
        selector.setFileFilter(new FileNameExtensionFilter("Audio (WAV, AU, AIFF)", "wav", "au", "aiff"));
        if (selector.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            cargarInformacion(selector.getSelectedFile());
        }
    }

    // Lee los datos del archivo sin necesidad de abrir la línea de audio
    private void cargarInformacion(File f) {
        try (AudioInputStream flujo = AudioSystem.getAudioInputStream(f)) {
            AudioFormat formato = flujo.getFormat();
            double segundos = flujo.getFrameLength() / formato.getFrameRate();
            archivo = f;
            lblArchivo.setText("Archivo: " + f.getName());
            lblFormato.setText(String.format("Formato: %.0f Hz, %d bits, %d canal(es)",
                    formato.getSampleRate(), formato.getSampleSizeInBits(), formato.getChannels()));
            lblDuracion.setText(String.format("Duración: %.1f segundos", segundos));
            detener();
        } catch (UnsupportedAudioFileException | IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo leer el archivo. Java solo reproduce WAV, AU y AIFF;\n"
                    + "para MP3 se necesita una biblioteca externa como JLayer.",
                    "Formato no compatible", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void reproducir() {
        if (archivo == null) {
            JOptionPane.showMessageDialog(this, "Primero abra un archivo de audio.");
            return;
        }
        detener();
        try (AudioInputStream flujo = AudioSystem.getAudioInputStream(archivo)) {
            clip = AudioSystem.getClip();
            clip.open(flujo);
            aplicarVolumen();

            // Cuando el audio termina, se libera el recurso
            final Clip actual = clip;
            actual.addLineListener(ev -> {
                if (ev.getType() == LineEvent.Type.STOP) {
                    SwingUtilities.invokeLater(() -> {
                        if (clip == actual) {
                            detener();
                        }
                    });
                }
            });

            clip.start();
            temporizador.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException
                | IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "No se pudo reproducir el audio:\n" + ex.getMessage(),
                    "Error de reproducción", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void detener() {
        temporizador.stop();
        if (clip != null) {
            Clip anterior = clip;
            clip = null;
            anterior.stop();
            anterior.close();
        }
        barra.setValue(0);
    }

    private void aplicarVolumen() {
        if (clip != null && clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
            FloatControl control = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            float valor = Math.max(control.getMinimum(), Math.min(control.getMaximum(), volumen.getValue()));
            control.setValue(valor);
        }
    }

    private void actualizarBarra() {
        if (clip != null && clip.isOpen() && clip.getMicrosecondLength() > 0) {
            barra.setValue((int) (1000.0 * clip.getMicrosecondPosition() / clip.getMicrosecondLength()));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AppAudioArchivo marco = new AppAudioArchivo();
            marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            marco.setSize(430, 330);
            marco.setLocationRelativeTo(null);
            marco.setVisible(true);
        });
    }
}
