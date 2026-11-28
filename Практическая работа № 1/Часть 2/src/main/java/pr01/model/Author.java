package pr01.model;

import java.util.Objects;

// Имя и пол фиксируются при создании автора. Адрес почты можно изменить через setEmail.
public class Author {
    private final String name;
    private String email;
    private final char gender;

    public Author(String name, String email, char gender) {
        // Приводим символ к верхнему регистру, чтобы одинаково принимать m и M.
        char normalizedGender = Character.toUpperCase(gender);
        if (normalizedGender != 'M' && normalizedGender != 'F' && normalizedGender != 'U') {
            throw new IllegalArgumentException("Пол обозначается символом M, F или U.");
        }
        this.name = Objects.requireNonNull(name);
        setEmail(email);
        this.gender = normalizedGender;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public char getGender() { return gender; }

    public void setEmail(String email) {
        this.email = Objects.requireNonNull(email);
    }

    @Override
    public String toString() {
        return name + " (" + Character.toLowerCase(gender) + ") at " + email;
    }
}
