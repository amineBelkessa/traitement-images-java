package TraitementImages;

import java.awt.image.BufferedImage;

public class GaussianFilter {
    public static BufferedImage applyGaussianFilter(BufferedImage image) {
        int width = image.getWidth();
        int height = image.getHeight();

        BufferedImage filteredImage = new BufferedImage(width, height, BufferedImage.TYPE_BYTE_GRAY); //BufferedImage.TYPE_INT_RGB si en veut trsiter le filtre avec limage en rgb il suffit de changer le dernier parametre de gris par celui ci

        // Matrice de filtre gaussien 5x5 prédéfinie
        double[][] gaussianMatrix = {
        	    { 1,  4,  6,  4,  1 },
        	    { 4, 16, 24, 16,  4 },
        	    { 6, 24, 36, 24,  6 },
        	    { 4, 16, 24, 16,  4 },
        	    { 1,  4,  6,  4,  1 }
        	};

        // Diviser la somme des valeurs de la matrice pour normaliser
        double sum = 256.0; // La somme des valeurs de la matrice gaussienne
        for (int i = 0; i < gaussianMatrix.length; i++) {
            for (int j = 0; j < gaussianMatrix[i].length; j++) {
                gaussianMatrix[i][j] /= sum;
            }
        }
        // Appliquer le filtre gaussien
        for (int y = 2; y < height - 2; y++) {
            for (int x = 2; x < width - 2; x++) {
                double sumGaussian = 0;
                // Parcourir la matrice gaussienne 5x5 autour du pixel actuel
                for (int i = -2; i <= 2; i++) {
                    for (int j = -2; j <= 2; j++) {
                        int pixelValue = (image.getRGB(x + i, y + j) >> 16) & 0xFF;
                        sumGaussian += pixelValue * gaussianMatrix[i + 2][j + 2];
                    }
                }
                // Définir la nouvelle valeur du pixel après l'application du filtre gaussien
                int newPixel = (int) sumGaussian;
                newPixel = Math.min(255, Math.max(0, newPixel)); // Assurer que la valeur est dans la plage 0-255
                newPixel = (newPixel << 16) | (newPixel << 8) | newPixel;
                filteredImage.setRGB(x, y, newPixel);
            }
        }

        return filteredImage;
    }
}

