package TraitementImages;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class ImageLoader {
    public static BufferedImage loadAndConvertToGrayscale(String imagePath) {
        try {
            // Charger l'image couleur depuis un fichier
            BufferedImage colorImage = ImageIO.read(new File(imagePath));

            // Convertir l'image couleur en niveaux de gris
            return convertToGrayscale(colorImage);

        } catch (IOException e) {
            System.err.println("Erreur lors du chargement et de la conversion de l'image : " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }

    private static BufferedImage convertToGrayscale(BufferedImage colorImage) {
        int width = colorImage.getWidth();
        int height = colorImage.getHeight();

        // Créer une nouvelle image en niveaux de gris
        BufferedImage grayscaleImage = new BufferedImage(width, height, BufferedImage.TYPE_BYTE_GRAY);

        // Convertir l'image couleur en niveaux de gris
        grayscaleImage.getGraphics().drawImage(colorImage, 0, 0, null);

        return grayscaleImage;
    }
}
