package TraitementImages;
import java.awt.image.BufferedImage;

public class SobelFilter {
    public static BufferedImage applySobelFilter(BufferedImage image) {
        int width = image.getWidth();
        int height = image.getHeight();
        BufferedImage gradientImage = new BufferedImage(width, height, BufferedImage.TYPE_BYTE_GRAY);  //BufferedImage.TYPE_INT_RGB si en veut trsiter le filtre avec limage en rgb il suffit de changer le dernier parametre de gris par celui ci

        // Filtre de Sobel horizontal
        int[][] sobelHorizontal = {
            { -1, -2, -1 },
            { 0, 0, 0 },
            { 1, 2, 1 }
        };

        // Filtre de Sobel vertical
        int[][] sobelVertical = {
            { -1, 0, 1 },
            {  -2,  0,  2 },
            {  -1,  0,  1 }
        };

        // Appliquer le filtre de Sobel horizontalement et verticalement
        for (int y = 1; y < height - 1; y++) {
            for (int x = 1; x < width - 1; x++) {
                int gradientX = calculateConvolution(image, x, y, sobelHorizontal);
                int gradientY = calculateConvolution(image, x, y, sobelVertical);

                // Calculer le gradient total en combinant les composantes horizontale et verticale
                int gradient = (int) Math.sqrt(gradientX * gradientX + gradientY * gradientY);

                // Assurer que la valeur est dans la plage 0-255
                gradient = Math.min(255, Math.max(0, gradient));

                // Définir la nouvelle valeur du pixel
                gradient = (gradient << 16) | (gradient << 8) | gradient;
                gradientImage.setRGB(x, y, gradient);
            }
        }

        return gradientImage;
    }

    private static int calculateConvolution(BufferedImage image, int x, int y, int[][] kernel) {
        int result = 0;

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                int pixelValue = (image.getRGB(x + i, y + j) >> 16) & 0xFF;
                result += pixelValue * kernel[i + 1][j + 1];
            }
        }

        return result;
    }
}
