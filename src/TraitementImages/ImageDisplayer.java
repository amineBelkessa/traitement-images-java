package TraitementImages;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class ImageDisplayer {
    public static void displayImage(BufferedImage image, String windowTitle) {
        // Créer une fenêtre pour afficher l'image d'origine
        JFrame frame = new JFrame(windowTitle);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Créer un JPanel personnalisé pour dessiner l'image
        ImagePanel imagePanel = new ImagePanel(image);
        frame.getContentPane().add(imagePanel);

        // Ajuster la taille de la fenêtre en fonction des dimensions de l'image
        int width = image.getWidth();
        int height = image.getHeight();
        frame.setSize(new Dimension(width, height));

        // Afficher la fenêtre
        frame.setVisible(true);
    }

    static class ImagePanel extends JPanel {
        private BufferedImage image;

        public ImagePanel(BufferedImage image) {
            this.image = image;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            // Dessiner l'image sur le JPanel
            g.drawImage(image, 0, 0, this);
        }
    }
}
