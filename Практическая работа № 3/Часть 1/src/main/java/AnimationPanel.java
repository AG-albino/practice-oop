import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.swing.JPanel;
import javax.swing.Timer;

// Таймер по очереди показывает кадры изображения.
final class AnimationPanel extends JPanel {
    private final BufferedImage sheet;
    private final int frameCount;
    private final int frameWidth;
    private final Timer timer;
    int frame;

    AnimationPanel(BufferedImage sheet, int frameCount) {
        if (frameCount < 2 || sheet.getWidth() % frameCount != 0) {
            throw new IllegalArgumentException(
                    "Ширина изображения должна делиться на число кадров (от 2).");
        }
        this.sheet = sheet;
        this.frameCount = frameCount;
        frameWidth = sheet.getWidth() / frameCount;
        setPreferredSize(new Dimension(frameWidth, sheet.getHeight()));
        timer = new Timer(125, event -> advance());
    }

    void advance() {
        // Остаток от деления возвращает анимацию к первому кадру после последнего.
        frame = (frame + 1) % frameCount;
        repaint();
    }

    @Override
    public void addNotify() {
        super.addNotify();
        timer.start();
    }

    @Override
    public void removeNotify() {
        timer.stop();
        super.removeNotify();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        int left = frame * frameWidth;
        graphics.drawImage(sheet, 0, 0, getWidth(), getHeight(),
                left, 0, left + frameWidth, sheet.getHeight(), this);
    }
}
