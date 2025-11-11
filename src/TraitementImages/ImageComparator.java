package TraitementImages;

import java.awt.image.BufferedImage;

public class ImageComparator {
    public static double compareImages(BufferedImage image1, BufferedImage image2) {
        int width = image1.getWidth();
        int height = image1.getHeight();

        int differences = 0;

        // Parcourir chaque pixel et comparer les valeurs
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgb1 = image1.getRGB(x, y);
                int rgb2 = image2.getRGB(x, y);

                // Comparer les composantes RVB de chaque pixel
                if (rgb1 != rgb2) {
                    differences++;
                }
            }
        }

        // Calculer le pourcentage de différence
        double totalPixels = width * height;
        double differencePercentage = (differences / totalPixels) * 100;

        return differencePercentage;
    }
}

