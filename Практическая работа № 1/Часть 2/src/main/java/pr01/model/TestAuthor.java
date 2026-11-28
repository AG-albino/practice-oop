package pr01.model;

// Проверяем создание автора, чтение его полей и смену адреса почты.
public class TestAuthor {
    public static void main(String[] args) {
        Author author = new Author("Tan Ah Teck", "old@example.org", 'M');
        System.out.println(author);
        author.setEmail("new@example.org");
        System.out.println(author.getName() + " | " + author.getGender() + " | " + author.getEmail());
    }
}
