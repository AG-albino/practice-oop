import java.awt.*;
import javax.swing.*;

// Выбранная страна определяет подпись.
final class CountryPanel extends JPanel {
    private static final String[] COUNTRIES = {"Australia", "China", "England", "Russia"};
    private static final String[] FACTS = {
            "Австралия. Столица — Канберра.",
            "Китай. Столица — Пекин.",
            "Англия. Столица — Лондон.",
            "Россия. Столица — Москва."
    };
    final JComboBox<String> countries = new JComboBox<>(COUNTRIES);
    final JLabel fact = new JLabel(FACTS[0]);

    CountryPanel() {
        super(new BorderLayout(8, 12));
        setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        add(countries, BorderLayout.NORTH);
        add(fact, BorderLayout.CENTER);
        // Индекс выбранной страны указывает на соответствующую подпись в FACTS.
        countries.addActionListener(event -> fact.setText(FACTS[countries.getSelectedIndex()]));
    }
}
