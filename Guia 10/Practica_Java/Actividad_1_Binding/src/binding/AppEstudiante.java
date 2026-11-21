package binding;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class AppEstudiante {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Estudiante modelo = new Estudiante("2025000549", "Fabrizio Andre Meza Moscoso",
                    "Ingeniería de Sistemas", 3);
            MarcoEstudiante marco = new MarcoEstudiante(modelo);
            marco.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            marco.pack();
            marco.setLocationRelativeTo(null);
            marco.setVisible(true);
        });
    }
}
