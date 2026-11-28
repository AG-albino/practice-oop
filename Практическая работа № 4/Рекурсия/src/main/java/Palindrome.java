// Сравниваем буквы с краёв слова и движемся к середине.
final class Palindrome {
    static boolean isPalindrome(String word, int left, int right) {
        if (left >= right) {
            return true;
        }
        return word.charAt(left) == word.charAt(right)
                && isPalindrome(word, left + 1, right - 1);
    }
}
