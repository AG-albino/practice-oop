import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.*;
import javax.swing.text.DefaultEditorKit;

// Редактор меняет текст и сохраняет его в файл.
final class Editor extends JPanel {
    final JTextArea text = new JTextArea(8, 32);
    final JButton save = new JButton("Сохранить");
    final JButton clear = new JButton("Очистить");
    final JMenuBar menus = new JMenuBar();

    Editor(Runnable closeWindow) {
        super(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        text.setLineWrap(true);
        text.setWrapStyleWord(true);

        JMenu file = new JMenu("Файл");
        JMenuItem saveItem = new JMenuItem("Сохранить");
        saveItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, KeyEvent.CTRL_DOWN_MASK));
        saveItem.addActionListener(event -> chooseFile());
        JMenuItem exit = new JMenuItem("Выйти");
        exit.addActionListener(event -> closeWindow.run());
        file.add(saveItem);
        file.addSeparator();
        file.add(exit);

        JMenu edit = new JMenu("Правка");
        addEditAction(edit, DefaultEditorKit.copyAction, "Копировать", KeyEvent.VK_C);
        addEditAction(edit, DefaultEditorKit.cutAction, "Вырезать", KeyEvent.VK_X);
        addEditAction(edit, DefaultEditorKit.pasteAction, "Вставить", KeyEvent.VK_V);

        JMenu help = new JMenu("Справка");
        JMenuItem about = new JMenuItem("О программе");
        about.addActionListener(event -> JOptionPane.showMessageDialog(this,
                "Редактор сохраняет текст в файл UTF-8. Для Правки выделите текст.",
                "Справка", JOptionPane.INFORMATION_MESSAGE));
        help.add(about);

        menus.add(file);
        menus.add(edit);
        menus.add(help);
        save.addActionListener(event -> chooseFile());
        clear.addActionListener(event -> text.setText(""));
        JPanel buttons = new JPanel(new GridLayout(1, 2, 8, 0));
        buttons.add(save);
        buttons.add(clear);
        add(buttons, BorderLayout.NORTH);
        add(new JScrollPane(text), BorderLayout.CENTER);
    }

    private void addEditAction(JMenu menu, String name, String label, int key) {
        JMenuItem item = new JMenuItem(label);
        item.setAccelerator(KeyStroke.getKeyStroke(key, KeyEvent.CTRL_DOWN_MASK));
        item.addActionListener(event -> text.getActionMap().get(name)
                .actionPerformed(new ActionEvent(text, ActionEvent.ACTION_PERFORMED, name)));
        menu.add(item);
    }

    // Диалог получает путь файла, а при замене существующего файла запрашивает подтверждение.
    private void chooseFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        Path path = chooser.getSelectedFile().toPath();
        if (Files.exists(path) && JOptionPane.showConfirmDialog(this,
                "Заменить существующий файл?", "Сохранение", JOptionPane.YES_NO_OPTION)
                != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            saveTo(path);
        } catch (IOException exception) {
            JOptionPane.showMessageDialog(this, exception.getMessage(),
                    "Ошибка сохранения", JOptionPane.ERROR_MESSAGE);
        }
    }

    void saveTo(Path path) throws IOException {
        Files.writeString(path, text.getText());
    }
}
