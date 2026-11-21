package multimedia;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.File;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.SwingUtilities;
import javax.swing.filechooser.FileNameExtensionFilter;

import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.scene.paint.Color;

// Aplicación similar (video): reproductor MP4 con JavaFX dentro de una ventana Swing
public class AppVideoFX extends JFrame {

    private final JFXPanel panelVideo = new JFXPanel();
    private final JButton btnAbrir = new JButton("Abrir video...");
    private final JButton btnReproducir = new JButton("Reproducir");
    private final JButton btnPausar = new JButton("Pausar");
    private final JButton btnDetener = new JButton("Detener");
    private final JSlider volumen = new JSlider(0, 100, 70);
    private final JLabel lblArchivo = new JLabel("Ningún video cargado");

    // Solo se usa dentro del hilo de JavaFX
    private MediaPlayer reproductor;

    public AppVideoFX() {
        super("Reproductor de video (JavaFX + Swing)");

        JPanel panelControles = new JPanel(new FlowLayout());
        panelControles.add(btnAbrir);
        panelControles.add(btnReproducir);
        panelControles.add(btnPausar);
        panelControles.add(btnDetener);
        panelControles.add(new JLabel("Volumen:"));
        panelControles.add(volumen);

        add(lblArchivo, BorderLayout.NORTH);
        add(panelVideo, BorderLayout.CENTER);
        add(panelControles, BorderLayout.SOUTH);

        btnAbrir.addActionListener(e -> abrirVideo());
        btnReproducir.addActionListener(e -> Platform.runLater(() -> {
            if (reproductor != null) {
                reproductor.play();
            }
        }));
        btnPausar.addActionListener(e -> Platform.runLater(() -> {
            if (reproductor != null) {
                reproductor.pause();
            }
        }));
        btnDetener.addActionListener(e -> Platform.runLater(() -> {
            if (reproductor != null) {
                reproductor.stop();
            }
        }));
        volumen.addChangeListener(e -> {
            final double valor = volumen.getValue() / 100.0;
            Platform.runLater(() -> {
                if (reproductor != null) {
                    reproductor.setVolume(valor);
                }
            });
        });

        // Si existe un video llamado video.mp4 en la carpeta del proyecto, se carga al iniciar
        File ejemplo = new File("video.mp4");
        if (ejemplo.exists()) {
            cargarVideo(ejemplo);
        }
    }

    private void abrirVideo() {
        JFileChooser selector = new JFileChooser(new File("."));
        selector.setFileFilter(new FileNameExtensionFilter("Video (MP4, FLV)", "mp4", "flv"));
        if (selector.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            cargarVideo(selector.getSelectedFile());
        }
    }

    private void cargarVideo(File archivo) {
        lblArchivo.setText("Video: " + archivo.getName());
        final double volumenInicial = volumen.getValue() / 100.0;
        final String ruta = archivo.toURI().toString();

        Platform.runLater(() -> {
            try {
                if (reproductor != null) {
                    reproductor.dispose();
                }
                Media media = new Media(ruta);
                reproductor = new MediaPlayer(media);
                reproductor.setVolume(volumenInicial);

                MediaView vista = new MediaView(reproductor);
                vista.setPreserveRatio(true);
                StackPane raiz = new StackPane(vista);
                raiz.setStyle("-fx-background-color: black;");
                vista.fitWidthProperty().bind(raiz.widthProperty());
                vista.fitHeightProperty().bind(raiz.heightProperty());

                panelVideo.setScene(new Scene(raiz, Color.BLACK));
                reproductor.play();
            } catch (RuntimeException ex) {
                final String mensaje = ex.getMessage();
                SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(this,
                        "No se pudo abrir el video:\n" + mensaje, "Error de video",
                        JOptionPane.ERROR_MESSAGE));
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AppVideoFX marco = new AppVideoFX();
            marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            marco.setSize(800, 560);
            marco.setLocationRelativeTo(null);
            marco.setVisible(true);
        });
    }
}
