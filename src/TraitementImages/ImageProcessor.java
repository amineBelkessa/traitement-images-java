package TraitementImages;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.SwingUtilities;

public class ImageProcessor {
    public static void main(String[] args) {
    	
        // Chemin des fichiers images
        String imagePath = "C:/Users/AKAM/eclipse-workspace/TraitementImages/image/walter1.jpg";
        String imagePath2 = "C:/Users/AKAM/eclipse-workspace/TraitementImages/image/walter2.jpg";

        try {
            // Charger les images depuis les fichiers
            BufferedImage originalImage = ImageIO.read(new File(imagePath));
            BufferedImage image2 = ImageIO.read(new File(imagePath2));

            // Assurer que les dimensions des images sont les mêmes
            if (originalImage.getWidth() != image2.getWidth() || originalImage.getHeight() != image2.getHeight()) {
                System.err.println("Les dimensions des images ne correspondent pas.");
                return;
            }
            

            // Définir une région d'intérêt (ROI)
            int roiX = 50;
            int roiY = 50;
            int roiWidth = 100;
            int roiHeight = 100;

            // Extraire les valeurs des pixels dans la ROI
            int[] rgbValues = originalImage.getRGB(roiX, roiY, roiWidth, roiHeight, null, 0, roiWidth);

            // Afficher les valeurs RVB des pixels dans la ROI
            for (int i = 0; i < rgbValues.length; i++) {
                int rgb = rgbValues[i];
                int red = (rgb >> 16) & 0xFF;
                int green = (rgb >> 8) & 0xFF;
                int blue = rgb & 0xFF;

                System.out.println("Pixel " + i + " - RVB : " + red + ", " + green + ", " + blue);
            }

            // Comparer les images pixel par pixel
            double differencePercentage = ImageComparator.compareImages(originalImage, image2);

            // Afficher le résultat de la comparaison
            System.out.println("Pourcentage de différence : " + differencePercentage + "%");

            // Afficher les dimensions de l'image
            int width = originalImage.getWidth();
            int height = originalImage.getHeight();
            System.out.println("Dimensions de l'image : " + width + " x " + height);

            // Créer une fenêtre pour afficher l'image
            ImageViewer.showImage(originalImage);
            String imagePath3 = "C:/Users/AKAM/eclipse-workspace/TraitementImages/image/image.jpg";

         // Charger et convertir l'image en niveaux de gris
         BufferedImage grayscaleImage = ImageLoader.loadAndConvertToGrayscale(imagePath3);

         // Vérifier si le chargement et la conversion ont réussi
         if (grayscaleImage != null) {
             // Le reste du code pour afficher, traiter, etc., l'image en niveaux de gris
         } 
         //afichage de limage en gris
         ImageViewer.showImage(grayscaleImage);
         BufferedImage originalImagemod = ImageLoader.loadAndConvertToGrayscale(imagePath);
      // Vérifier si le chargement et la conversion ont réussi
         if (originalImagemod != null) {
             // Appliquer le filtre moyen
             BufferedImage filteredImage = ImageFilter.applyMeanFilter(originalImage);

             // Afficher l'image filtrée avec moyen filter
             ImageDisplayer.displayImage(filteredImage, "Image après le filtre moyen");
             
          // Appliquer le filtre gaussien
             BufferedImage filteredImagegaus = GaussianFilter.applyGaussianFilter(originalImage);

             // Afficher l'image filtrée gaussien filter
             ImageDisplayer.displayImage(filteredImagegaus, "Image après le filtre gaussien");
             
             // Appliquer le filtre de Sobel pour la détection de contours
             BufferedImage gradientImage = SobelFilter.applySobelFilter(originalImage);

             // Afficher l'image des contours
             ImageDisplayer.displayImage(gradientImage, "Image des contours (Sobel)");
         }
         
    

      

        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture des fichiers images : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
