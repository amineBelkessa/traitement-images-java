package TraitementImages;

import java.awt.image.BufferedImage;

public class ImageFilter {
    public static BufferedImage applyMeanFilter(BufferedImage image) {
        int width = image.getWidth();
        int height = image.getHeight();

        BufferedImage filteredImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB); //BufferedImage.TYPE_BYTE_GRAY si en veut trsiter le filtre avec limage en gris il suffit de changer le dernier parametre de rgb par celui ci

        // Appliquer le filtre moyen (filtre de lissage)
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int sumRed = 0, sumGreen = 0, sumBlue = 0;
                int pixelCount = 0;

                // Parcourir la matrice 3x3 autour du pixel actuel
                for (int i = -1; i <= 1; i++) {
                    for (int j = -1; j <= 1; j++) {
                        int currentX = Math.min(Math.max(x + i, 0), width - 1);
                        int currentY = Math.min(Math.max(y + j, 0), height - 1);

                        int pixel = image.getRGB(currentX, currentY);
                        sumRed += (pixel >> 16) & 0xFF;
                        sumGreen += (pixel >> 8) & 0xFF;
                        sumBlue += pixel & 0xFF;

                        pixelCount++;
                    }
                }

                // Calculer la moyenne et définir la nouvelle valeur du pixel
                int averageRed = sumRed / pixelCount;
                int averageGreen = sumGreen / pixelCount;
                int averageBlue = sumBlue / pixelCount;

                int newPixel = (averageRed << 16) | (averageGreen << 8) | averageBlue;
                filteredImage.setRGB(x, y, newPixel);
            }
        }
        return filteredImage;
    }
}


