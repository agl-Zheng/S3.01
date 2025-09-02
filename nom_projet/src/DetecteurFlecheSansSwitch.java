package nom_projet.src;

import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Map;

public class DetecteurFlecheSansSwitch extends JFrame {

    private final Map<Integer, String> directions = new HashMap<>();

    public DetecteurFlecheSansSwitch() {
        setTitle("Détecteur de flèche directionnelle");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Remplir la map avec les codes touches et messages correspondants
        directions.put(KeyEvent.VK_LEFT, "Flèche Gauche détectée");
        directions.put(KeyEvent.VK_RIGHT, "Flèche Droite détectée");
        directions.put(KeyEvent.VK_UP, "Flèche Haut détectée");
        directions.put(KeyEvent.VK_DOWN, "Flèche Bas détectée");

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                String message = directions.get(e.getKeyCode());
                if (message != null) {
                    System.out.println(message);
                }
            }
        });

        setVisible(true);
        this.requestFocusInWindow();  // pour s'assurer que la fenêtre a le focus clavier
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DetecteurFlecheSansSwitch());
    }
}

