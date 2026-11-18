package esquemas;

import javax.swing.JFrame;

public class App {

    // CAMBIAR AQUI los nombres de los integrantes del grupo
    static final String INTEGRANTES = "Integrante 1, Integrante 2, Integrante 3";

    public static void main(String[] args) {

        MarcoFlow flow = new MarcoFlow("FlowLayout - " + INTEGRANTES);
        flow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        flow.setSize(450, 200);
        flow.setLocation(50, 50);
        flow.setVisible(true);

        MarcoBorder border = new MarcoBorder("BorderLayout - " + INTEGRANTES);
        border.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        border.setSize(450, 200);
        border.setLocation(100, 150);
        border.setVisible(true);

        MarcoGrid grid = new MarcoGrid("GridLayout - " + INTEGRANTES);
        grid.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        grid.setSize(450, 200);
        grid.setLocation(150, 250);
        grid.setVisible(true);
    }
}
