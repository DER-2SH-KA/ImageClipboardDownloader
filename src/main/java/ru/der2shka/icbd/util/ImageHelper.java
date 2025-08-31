package ru.der2shka.icbd.util;

import javafx.embed.swing.SwingFXUtils;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class ImageHelper {
    public static boolean saveImageAsPNG(BufferedImage image, String filePath) {
        try {
            File outputFile = new File(filePath);

            boolean success = ImageIO.write(image, "png", outputFile);

            if (success) return true;
        }
        catch (Exception ex) {
            ex.printStackTrace();
        }

        return false;
    }

    public static BufferedImage toBufferedImage(javafx.scene.image.Image image) {
        return SwingFXUtils.fromFXImage(image, null);
    }
}
