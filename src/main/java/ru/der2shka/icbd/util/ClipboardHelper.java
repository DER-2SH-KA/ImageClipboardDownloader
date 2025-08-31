package ru.der2shka.icbd.util;

import javafx.embed.swing.SwingFXUtils;
import javafx.scene.image.Image;

import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.image.BufferedImage;
import java.util.Objects;
import java.util.Optional;

public class ClipboardHelper {
    private final static Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();

    public static String getTextFromClipboard()
    {
        try {
            Transferable transferable = clipboard.getContents(null);

            if (transferable.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                String text = transferable.getTransferData(DataFlavor.stringFlavor).toString();
                return text;
            }
        }
        catch (Exception ex) {
            ex.printStackTrace();
        }

        System.err.println("Couldn't get String data from the clipboard");
        return "--None--";
    }

    public static Optional<Image> getImageFromClipboard() {
        try {
            Transferable transferable = clipboard.getContents(null);

            if (Objects.nonNull(transferable) && transferable.isDataFlavorSupported(DataFlavor.imageFlavor)) {
                Object flavor = (java.awt.Image) transferable.getTransferData(DataFlavor.imageFlavor);

                if (flavor instanceof BufferedImage bufferedImage) {
                    return Optional.of(SwingFXUtils.toFXImage(bufferedImage, null));
                }
            }
        }
        catch (Exception ex) {
            ex.printStackTrace();
        }

        System.err.println("Couldn't get Image data from the clipboard");
        return Optional.empty();
    }
}
