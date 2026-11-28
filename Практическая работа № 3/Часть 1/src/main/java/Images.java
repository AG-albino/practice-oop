import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Path;
import javax.imageio.ImageIO;
import javax.swing.*;

// Читаем изображения для просмотра и анимации.
final class Images {
    private Images() {
    }

    static JPanel imagePanel(Path path) throws IOException {
        BufferedImage image = readImage(path);
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        panel.add(new JScrollPane(new JLabel(new ImageIcon(image))), BorderLayout.CENTER);
        panel.setPreferredSize(new Dimension(
                Math.min(760, image.getWidth() + 26), Math.min(500, image.getHeight() + 26)));
        return panel;
    }

    static BufferedImage readImage(Path path) throws IOException {
        BufferedImage image = ImageIO.read(path.toFile());
        if (image == null) {
            throw new IOException("Не удалось распознать формат изображения: " + path);
        }
        return image;
    }
}
