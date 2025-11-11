package TraitementImages;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class UserInterface {
	private BufferedImage originalImage;
    private BufferedImage filteredImage;

    private JFrame frame;
    
    public UserInterface() {
        initializeUI();
    }

    private void initializeUI() {
        frame = new JFrame("Image Processor");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        //panel.setLayout(new GridLayout(5, 100, 1, 1));

        JButton loadImageButton = new JButton("Charger une image");
        loadImageButton.addActionListener(new LoadImageButtonListener());
        panel.add(loadImageButton);

        JButton applyMeanFilterButton = new JButton("Filtrage Moyen");
        applyMeanFilterButton.addActionListener(new ApplyMeanFilterListener());
        panel.add(applyMeanFilterButton);

        JButton applyGaussianFilterButton = new JButton("Filtrage Gaussien");
        applyGaussianFilterButton.addActionListener(new ApplyGaussianFilterListener());
        panel.add(applyGaussianFilterButton);

        JButton applySobelFilterButton = new JButton("Filtrage de Sobel");
        applySobelFilterButton.addActionListener(new ApplySobelFilterListener());
        panel.add(applySobelFilterButton);

        JLabel originalImageLabel = new JLabel("Image d'origine");
        panel.add(originalImageLabel);

        // Ajoutez une étiquette pour afficher l'image
        JLabel imageDisplayLabel = new JLabel();
        panel.add(imageDisplayLabel);

        frame.getContentPane().add(panel);
        frame.pack();
        frame.setVisible(true);
    }
    private BufferedImage resizeImage(BufferedImage originalImage, int targetWidth, int targetHeight) {
        Image resultingImage = originalImage.getScaledInstance(targetWidth, targetHeight, Image.SCALE_DEFAULT);
        BufferedImage resizedImage = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_ARGB);

        Graphics2D g2d = resizedImage.createGraphics();
        g2d.drawImage(resultingImage, 0, 0, null);
        g2d.dispose();

        return resizedImage;
    }

    public void setImage(BufferedImage newImage) {
        originalImage = newImage;

        // Mettez à jour l'étiquette de l'image d'origine
        ((JLabel) ((JPanel) frame.getContentPane().getComponent(0)).getComponent(4))
                .setIcon(new ImageIcon(originalImage));

        // Réinitialiser l'image filtrée
        filteredImage = null;
    }

    private class LoadImageButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Choisir une image");
            fileChooser.setFileFilter(new FileNameExtensionFilter("Images", "jpg", "jpeg", "png", "gif", "bmp"));

            int userSelection = fileChooser.showOpenDialog(null);

            if (userSelection == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();

                try {
                    BufferedImage selectedImage = ImageIO.read(selectedFile);
          
                    
                    BufferedImage resizedImage = resizeImage(selectedImage, 600, 300);

                    setImage(resizedImage);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        }
    }
    

    private class ApplyMeanFilterListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Appliquer le filtre moyen à l'image d'origine
            filteredImage = ImageFilter.applyMeanFilter(originalImage);
            updateImageDisplay();
        }
    }

    private class ApplyGaussianFilterListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Appliquer le filtre gaussien à l'image d'origine
            filteredImage = GaussianFilter.applyGaussianFilter(originalImage);
            updateImageDisplay();
        }
    }

    private class ApplySobelFilterListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            // Appliquer le filtre de Sobel à l'image d'origine
            filteredImage = SobelFilter.applySobelFilter(originalImage);
            updateImageDisplay();
        }
    }
    

   

    private void updateImageDisplay() {
        // Mettez à jour l'étiquette d'affichage de l'image avec l'image filtrée
        ((JLabel) ((JPanel) frame.getContentPane().getComponent(0)).getComponent(5))
                .setIcon(new ImageIcon(filteredImage));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new UserInterface();
        });
    }
}





